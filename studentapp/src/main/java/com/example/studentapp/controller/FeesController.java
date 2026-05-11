// FeesController.java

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

@Controller
public class FeesController {

    @Autowired
    private FeesRepository feesRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private CourseRepository courseRepo;


    // =========================
    // ADMIN PAGE
    // =========================

    @GetMapping("/fees")
    public String feesPage(Model model) {

        model.addAttribute("students",
                studentRepo.findAll());

        model.addAttribute("courses",
                courseRepo.findAll());

        return "fees";
    }


    // =========================
    // SAVE FEES
    // =========================

    @PostMapping("/save-fees")
public String saveFees(@RequestParam int studentId,
                       @RequestParam int courseId,
                       @RequestParam double paidAmount,
                       @RequestParam String paymentDate) {

    Student student =
            studentRepo.findById(studentId).orElse(null);

    Course course =
            courseRepo.findById(courseId).orElse(null);

    if(student == null || course == null){
        return "redirect:/fees";
    }

    Fees fees = new Fees();

    fees.setStudent(student);

    fees.setCourse(course);

    // AUTO COURSE FEE
    fees.setTotalFee(course.getFee());

    fees.setPaidAmount(paidAmount);

    // AUTO REMAINING
    fees.setRemainingAmount(
            course.getFee() - paidAmount
    );

    fees.setPaymentDate(
            LocalDate.parse(paymentDate)
    );

    feesRepo.save(fees);

    return "redirect:/fees-list";
}


    // =========================
    // ADMIN FEES LIST
    // =========================

    @GetMapping("/fees-list")
    public String feesList(Model model) {

        model.addAttribute("list",
                feesRepo.findAll());

        return "fees-list";
    }


    // =========================
    // STUDENT FEES VIEW
    // =========================

   @GetMapping("/my-fees")
public String myFees(Model model,
                     Authentication auth) {

    String username = auth.getName();

    Student student =
            studentRepo.findByNameIgnoreCase(username);

    if(student == null){

        model.addAttribute("list", List.of());

        return "my-fees";
    }

    List<Fees> feesList =
            feesRepo.findByStudentId(student.getId());

    model.addAttribute("list", feesList);

    return "my-fees";
}}
