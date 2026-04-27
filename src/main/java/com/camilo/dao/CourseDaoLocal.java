package com.camilo.dao;

import com.camilo.model.Course;
import java.util.List;
import javax.ejb.Local;

@Local
public interface CourseDaoLocal {

    void addCourse(Course course);

    void editCourse(Course course);

    void deleteCourse(int courseId);

    Course getCourse(int courseId);

    List<Course> getCoursesByStudent(int studentId);

    List<Course> getAllCourses();
}
