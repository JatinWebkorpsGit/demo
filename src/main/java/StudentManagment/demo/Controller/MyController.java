package StudentManagment.demo.Controller;


import StudentManagment.demo.Entity.Course;
import StudentManagment.demo.Services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MyController {

    @Autowired
    private CourseService cs;

    @GetMapping("/courses")
    public List<Course> getAll(){
        return cs.getCourses();
    }

    @GetMapping("/courses/{id}")
    public Course getSingleCourse(@PathVariable String id){
        return cs.getCourse(Long.parseLong(id));
    }

    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course){
        return cs.addCourse(course);
    }

    @PutMapping("/courses/{id}")
    public Course updateCourse(@RequestBody Course course,@PathVariable String id){
        return cs.updateCourse(Long.parseLong(id),course);
    }

    @DeleteMapping("/courses/{id}")
    public boolean deleteCourse(@PathVariable String id){
        return cs.deleteCourse(Long.parseLong(id));
    }

}
