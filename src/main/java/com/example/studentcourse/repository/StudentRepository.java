package com.example.studentcourse.repository;

import com.example.studentcourse.model.Student;
import com.example.studentcourse.dto.StudentCourseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query("SELECT new com.example.studentcourse.dto.StudentCourseDTO(s.name, c.title, c.description) FROM Student s JOIN s.courses c")
    List<StudentCourseDTO> getStudentCoursesInnerJoin();
}
