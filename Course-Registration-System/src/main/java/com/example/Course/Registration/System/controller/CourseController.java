package com.example.Course.Registration.System.controller;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.repository.CourseRegistryRepo;
import com.example.Course.Registration.System.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:63342")
public class CourseController {
    @Autowired
    CourseService courseService;

    @GetMapping("courses")
    public List<Course> availableCourses()
    {
        return courseService.availableCourses();
    }

    @GetMapping("courses/enrolled")
    public List<CourseRegistry> enrolledStudents()
    {
        return courseService.enrolledStudents();
    }

    @PostMapping("courses/register")

    public String enrolleCourse(@RequestParam("name")String name,
                                @RequestParam("emailId") String emailId,
                                @RequestParam("courseName") String courseName)
    {
       courseService.enrollCourse(name,emailId,courseName);
       return "Congratulations!" + name + " Enrolled Successfully!" + courseName;
    }

    @DeleteMapping("courses/{id}")
    public String deleteEnrollment(@PathVariable Integer id) {

        courseService.deleteEnrollment(id);
        return "Deleted Successfully for ID: " + id;

    }


}
