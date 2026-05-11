package com.example.studentapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.studentapp.model.Course;
import com.example.studentapp.repository.AttendanceRepository;
import com.example.studentapp.repository.CourseRepository;
import com.example.studentapp.repository.EnrollmentRepository;
import com.example.studentapp.repository.FeesRepository;

@Controller
public class CourseController {
    @Autowired
    private AttendanceRepository attendanceRepo;

    @Autowired
    private CourseRepository repo;

    @Autowired
    private EnrollmentRepository enrollRepo;

    @Autowired
    private FeesRepository feesRepo;

    @GetMapping("/courses")
    public String viewCourses(Model model) {

        model.addAttribute("courses", repo.findAll());

        return "courses";
    }

    @GetMapping("/add-course")
    public String addCourseForm(Model model) {

        model.addAttribute("course", new Course());

        return "add-course";
    }

    @PostMapping("/save-course")
    public String saveCourse(@ModelAttribute Course course) {

        repo.save(course);

        return "redirect:/courses";
    }

    @GetMapping("/delete-course/{id}")
    public String deleteCourse(@PathVariable int id) {

        attendanceRepo.deleteByCourseId(id);

        enrollRepo.deleteByCourseId(id);

        feesRepo.deleteByCourseId(id);

        repo.deleteById(id);

        return "redirect:/courses";
    }
}