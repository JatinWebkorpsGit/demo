package StudentManagment.demo.Services;

import StudentManagment.demo.Entity.Course;

import java.util.List;

public interface CourseService {
    public List<Course> getCourses();

    public Course getCourse(Long id);

    public Course addCourse(Course course);

    public Course updateCourse(long id,Course course);

    public boolean deleteCourse(long id);
}


