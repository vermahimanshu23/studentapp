// AttendanceController.java

package com.example.studentapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.studentapp.model.*;
import com.example.studentapp.repository.*;

import java.time.LocalDate;

@Controller
public class AttendanceController {

    @Autowired
    private AttendanceRepository attendanceRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private CourseRepository courseRepo;


    // =========================
    // ADMIN PAGE
    // =========================

    @GetMapping("/attendance")
    public String attendancePage(Model model) {

        model.addAttribute("students",
                studentRepo.findAll());

        model.addAttribute("courses",
                courseRepo.findAll());

        return "attendance";
    }


    // =========================
    // SAVE ATTENDANCE
    // =========================

    @PostMapping("/save-attendance")
    public String saveAttendance(
            @RequestParam("studentId") int studentId,
            @RequestParam("courseId") int courseId,
            @RequestParam("status") String status,
            @RequestParam("date") String date) {

        Student student =
                studentRepo.findById(studentId).orElse(null);

        Course course =
                courseRepo.findById(courseId).orElse(null);

        if (student == null || course == null) {
            return "redirect:/attendance";
        }

        Attendance attendance = new Attendance();

        attendance.setStudent(student);

        attendance.setCourse(course);

        attendance.setStatus(status);

        attendance.setDate(LocalDate.parse(date));

        attendanceRepo.save(attendance);

        return "redirect:/attendance-list";
    }


    // =========================
    // ADMIN ATTENDANCE LIST
    // =========================

    @GetMapping("/attendance-list")
    public String attendanceList(Model model) {

        model.addAttribute("list",
                attendanceRepo.findAll());

        return "attendance-list";
    }


    // =========================
    // STUDENT VIEW
    // =========================

    @GetMapping("/my-attendance")
    public String myAttendance(Model model,
                               Authentication auth) {

        String username = auth.getName();

        Student student =
                studentRepo.findByNameIgnoreCase(username);

        if (student == null) {
            return "redirect:/dashboard";
        }

        model.addAttribute("list",
                attendanceRepo.findByStudentId(student.getId()));

        return "my-attendance";
    }
}