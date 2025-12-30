package StudentManagment.demo.Services;

import StudentManagment.demo.Dao.CourseDao;
import StudentManagment.demo.Entity.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService{

    List<Course> list;

    @Autowired
    private CourseDao cd;

    public CourseServiceImpl(){
//        list= new ArrayList<>();
//        list.add(new Course(145,"Java","This Book is for core java"));
//        list.add(new Course(146,"Python","This Book is for python"));
//        list.add(new Course(147,"C#","This Book is for C#"));
//        list.add(new Course(148,"C++","This Book is for C++"));
    }

//    public List<Course> getCourses(){
//
//        return list;
//    }

    public List<Course> getCourses(){

        return cd.findAll();
    }

//    public Course getCourse(Long id){
//        for(Course c:list){
//            if(c.getId()==id)
//            {
//                return c;
//            }
//        }
//        return null;
//    }

    public Course getCourse(Long id){

        return cd.getOne(id);
    }

//    public Course addCourse(Course course){
//        list.add(course);
//        return course;
//    }

    public Course addCourse(Course course){
        return cd.save(course);
    }

//    public Course updateCourse(long id,Course course){
//
//        for(Course c:list){
//            if(c.getId()==id)
//            {
//                c.setDescription(course.getDescription());
//                c.setId(course.getId());
//                c.setTitle(course.getTitle());
//                return c;
//            }
//        }
//        return null;
//    }

    public Course updateCourse(long id,Course course){


        return cd.save(course);
    }

//    public boolean deleteCourse(long id){
//        for(Course c:list){
//            if(c.getId()==id)
//            {
//                list.remove(c);
//                return true;
//            }
//        }
//        return false;
//    }

    public boolean deleteCourse(long id){

        Course c=cd.getOne(id);
        cd.delete(c);
        return false;
    }
}
