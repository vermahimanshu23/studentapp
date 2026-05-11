package com.example.studentapp.controller;

import com.example.studentapp.model.*;

import com.example.studentapp.repository.*;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

import java.util.List;

import java.util.UUID;

@Controller
public class PaymentController {
    @Autowired
    private FeesRepository feesRepo;

    @Autowired
    private PaymentRepository paymentRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private CourseRepository courseRepo;


    // =========================
    // PAYMENT PAGE
    // =========================

    @GetMapping("/pay-fees")
    public String payFeesPage(Model model) {

        model.addAttribute("courses",
                courseRepo.findAll());

        return "pay-fees";
    }


    // =========================
    // SAVE PAYMENT
    // =========================

   @PostMapping("/save-payment")
public String savePayment(@RequestParam int courseId,
                          @RequestParam double amount,
                          Authentication auth) {

    String username = auth.getName();

    Student student =
            studentRepo.findByNameIgnoreCase(username);

    if(student == null){
        return "redirect:/dashboard";
    }

    Course course =
            courseRepo.findById(courseId).orElse(null);

    if(course == null){
        return "redirect:/pay-fees";
    }

    // =========================
    // SAVE PAYMENT HISTORY
    // =========================

    Payment payment = new Payment();

    payment.setStudent(student);

    payment.setCourse(course);

    payment.setAmount(amount);

    payment.setPaymentDate(LocalDate.now());

    payment.setTransactionId(
            UUID.randomUUID()
                    .toString()
                    .substring(0,8)
                    .toUpperCase()
    );

    paymentRepo.save(payment);

    // =========================
    // UPDATE FEES TABLE
    // =========================

    List<Fees> feesList =
            feesRepo.findByStudentId(student.getId());

    Fees existingFees = feesList.stream()
            .filter(f ->
                    f.getCourse().getId() == courseId)
            .findFirst()
            .orElse(null);

    if(existingFees == null){

        Fees fees = new Fees();

        fees.setStudent(student);

        fees.setCourse(course);

        fees.setTotalFee(course.getFee());

        fees.setPaidAmount(amount);

        fees.setRemainingAmount(
                course.getFee() - amount
        );

        fees.setPaymentDate(LocalDate.now());

        feesRepo.save(fees);

    } else {

        double updatedPaid =
                existingFees.getPaidAmount() + amount;

        existingFees.setPaidAmount(updatedPaid);

        existingFees.setRemainingAmount(
                existingFees.getTotalFee() - updatedPaid
        );

        existingFees.setPaymentDate(LocalDate.now());

        feesRepo.save(existingFees);
    }

    return "redirect:/payment-history";
}


    // =========================
    // PAYMENT HISTORY
    // =========================

    @GetMapping("/payment-history")
    public String paymentHistory(Model model,
                                 Authentication auth) {

        String username = auth.getName();

        Student student =
                studentRepo.findByNameIgnoreCase(username);

        if(student == null){

            model.addAttribute("payments",
                    List.of());

            return "payment-history";
        }

        model.addAttribute("payments",
                paymentRepo.findByStudentId(student.getId()));

        return "payment-history";
    }
}