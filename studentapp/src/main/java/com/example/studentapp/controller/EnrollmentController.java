package com.example.studentapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.studentapp.model.*;
import com.example.studentapp.repository.*;

import java.util.List;

@Controller
public class EnrollmentController {

    @Autowired
    private EnrollmentRepository enrollRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private CourseRepository courseRepo;

   


    // ================= ADMIN =================

    @GetMapping("/enroll")
    public String enrollForm(Model model) {

        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("courses", courseRepo.findAll());

        return "enroll";
    }


    @PostMapping("/save-enroll")
    public String saveEnroll(@RequestParam int studentId,
                             @RequestParam int courseId) {

        Student student = studentRepo.findById(studentId).orElse(null);
        Course course = courseRepo.findById(courseId).orElse(null);

        if (student == null || course == null) {
            return "redirect:/enroll";
        }

        List<Enrollment> existing =
                enrollRepo.findByStudentId(studentId);

        boolean alreadyEnrolled = existing.stream()
                .anyMatch(e -> e.getCourse().getId() == courseId);

        if (!alreadyEnrolled) {

            Enrollment e = new Enrollment();

            e.setStudent(student);
            e.setCourse(course);

            enrollRepo.save(e);
        }

        return "redirect:/enrollments";
    }
    // EnrollmentController.java

@GetMapping("/delete-enrollment/{id}")
public String deleteEnrollment(@PathVariable int id) {

    enrollRepo.deleteById(id);

    return "redirect:/enrollments";
}


    @GetMapping("/enrollments")
    public String viewEnrollments(Model model) {

        model.addAttribute("list", enrollRepo.findAll());

        return "enrollments";
    }


    // ================= STUDENT =================

    @GetMapping("/my-courses")
    public String myCourses(Model model,
                            Authentication auth) {

        String username = auth.getName();

        Student student = studentRepo.findByNameIgnoreCase(username);

        if (student == null) {

            model.addAttribute("courses", List.of());

            return "my-courses";
        }

        List<Enrollment> enrollments =
                enrollRepo.findByStudentId(student.getId());

        List<Course> courses = enrollments.stream()
                .map(Enrollment::getCourse)
                .toList();

        model.addAttribute("courses", courses);

        return "my-courses";
    }


    @GetMapping("/available-courses")
    public String availableCourses(Model model) {

        model.addAttribute("courses", courseRepo.findAll());

        return "available-courses";
    }


    @PostMapping("/student-enroll")
    public String studentEnroll(@RequestParam int courseId,
                                Authentication auth) {

        String username = auth.getName();

        Student student = studentRepo.findByNameIgnoreCase(username);

        if (student == null) {
            return "redirect:/dashboard";
        }

        Course course = courseRepo.findById(courseId).orElse(null);

        if (course == null) {
            return "redirect:/available-courses";
        }

        List<Enrollment> existing =
                enrollRepo.findByStudentId(student.getId());

        boolean alreadyEnrolled = existing.stream()
                .anyMatch(e -> e.getCourse().getId() == courseId);

        if (!alreadyEnrolled) {

            Enrollment e = new Enrollment();

            e.setStudent(student);
            e.setCourse(course);

            enrollRepo.save(e);
        }

        return "redirect:/my-courses";
    }
}