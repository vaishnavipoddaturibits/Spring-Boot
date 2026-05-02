package com.example.studentcourse.service;

import com.example.studentcourse.model.Student;
import com.example.studentcourse.model.Course;
import com.example.studentcourse.dto.StudentCourseDTO;
import com.example.studentcourse.repository.StudentRepository;
import com.example.studentcourse.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentCourseService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentCourseService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
    
    public List<Course> searchCourses(String keyword, String category) {
        boolean hasKeyword = keyword != null && !keyword.isEmpty();
        boolean hasCategory = category != null && !category.equals("All");
        
        if (hasKeyword && hasCategory) {
            return courseRepository.findByTitleContainingIgnoreCaseAndCategory(keyword, category);
        } else if (hasKeyword) {
            return courseRepository.findByTitleContainingIgnoreCase(keyword);
        } else if (hasCategory) {
            return courseRepository.findByCategory(category);
        } else {
            return courseRepository.findAll();
        }
    }

    public List<StudentCourseDTO> getStudentCoursesInnerJoin() {
        return studentRepository.getStudentCoursesInnerJoin();
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }
    
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
