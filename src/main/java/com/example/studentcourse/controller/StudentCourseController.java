package com.example.studentcourse.controller;

import com.example.studentcourse.model.Student;
import com.example.studentcourse.model.Course;
import com.example.studentcourse.service.StudentCourseService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentCourseController {

    private final StudentCourseService service;

    public StudentCourseController(StudentCourseService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String listEntities(@RequestParam(required = false) String search, 
                               @RequestParam(required = false) String category, 
                               Model model) {
        model.addAttribute("students", service.getAllStudents());
        model.addAttribute("courses", service.searchCourses(search, category));
        model.addAttribute("joined", service.getStudentCoursesInnerJoin());
        model.addAttribute("searchKeyword", search);
        model.addAttribute("selectedCategory", category == null ? "All" : category);
        return "list";
    }

    @GetMapping("/add-student")
    public String showAddStudentForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("pageTitle", "Add New Student");
        return "form-student";
    }

    @PostMapping("/add-student")
    public String addStudent(@ModelAttribute Student student, RedirectAttributes redirectAttributes) {
        try {
            service.saveStudent(student);
            redirectAttributes.addFlashAttribute("successMessage", "Student saved successfully!");
            return "redirect:/";
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Integrity violation: Ensure email is unique.");
            return "redirect:/add-student";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
            return "redirect:/add-student";
        }
    }

    @GetMapping("/add-course")
    public String showAddCourseForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("students", service.getAllStudents());
        model.addAttribute("pageTitle", "Add New Course");
        return "form-course";
    }

    @PostMapping("/add-course")
    public String addCourse(@ModelAttribute Course course, @RequestParam("studentId") Long studentId, RedirectAttributes redirectAttributes) {
        try {
            Student student = service.getStudentById(studentId);
            course.setStudent(student);
            service.saveCourse(course);
            redirectAttributes.addFlashAttribute("successMessage", "Course saved successfully!");
            return "redirect:/";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
            return "redirect:/add-course";
        }
    }

    @GetMapping("/update-student/{id}")
    public String showUpdateStudentForm(@PathVariable Long id, Model model) {
        Student student = service.getStudentById(id);
        model.addAttribute("student", student);
        model.addAttribute("pageTitle", "Edit Student");
        return "form-student";
    }

    @PostMapping("/update-student/{id}")
    public String updateStudent(@PathVariable Long id, @ModelAttribute Student studentDetails, RedirectAttributes redirectAttributes) {
        try {
            Student student = service.getStudentById(id);
            student.setName(studentDetails.getName());
            student.setEmail(studentDetails.getEmail());
            service.saveStudent(student);
            redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully!");
            return "redirect:/";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating student.");
            return "redirect:/update-student/" + id;
        }
    }

    @GetMapping("/update-course/{id}")
    public String showUpdateCourseForm(@PathVariable Long id, Model model) {
        Course course = service.getCourseById(id);
        model.addAttribute("course", course);
        model.addAttribute("students", service.getAllStudents());
        model.addAttribute("pageTitle", "Edit Course");
        return "form-course";
    }

    @PostMapping("/update-course/{id}")
    public String updateCourse(@PathVariable Long id, @ModelAttribute Course courseDetails, @RequestParam("studentId") Long studentId, RedirectAttributes redirectAttributes) {
        try {
            Course course = service.getCourseById(id);
            course.setTitle(courseDetails.getTitle());
            course.setDescription(courseDetails.getDescription());
            course.setCategory(courseDetails.getCategory());
            Student student = service.getStudentById(studentId);
            course.setStudent(student);
            service.saveCourse(course);
            redirectAttributes.addFlashAttribute("successMessage", "Course updated successfully!");
            return "redirect:/";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating course.");
            return "redirect:/update-course/" + id;
        }
    }

    @GetMapping("/delete-student/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            service.deleteStudent(id);
            redirectAttributes.addFlashAttribute("successMessage", "Student deleted successfully!");
        } catch(Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Cannot delete student. They may be assigned to courses.");
        }
        return "redirect:/";
    }

    @GetMapping("/delete-course/{id}")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            service.deleteCourse(id);
            redirectAttributes.addFlashAttribute("successMessage", "Course deleted successfully!");
        } catch(Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Cannot delete course.");
        }
        return "redirect:/";
    }
}
