package com.example.studentapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import org.springframework.transaction.annotation.Transactional;

import com.example.studentapp.model.Attendance;

import java.util.List;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Integer> {

    List<Attendance> findByStudentId(int studentId);

    @Transactional
    @Modifying
    @Query("DELETE FROM Attendance a WHERE a.course.id = :courseId")
    void deleteByCourseId(int courseId);
}