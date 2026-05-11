package com.example.studentapp.repository;

import com.example.studentapp.model.Fees;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface FeesRepository
        extends JpaRepository<Fees, Integer> {

    List<Fees> findByStudentId(int studentId);

    @Transactional
    @Modifying
    @Query("DELETE FROM Fees f WHERE f.course.id = :courseId")
    void deleteByCourseId(int courseId);
}