package com.camilo.dao;

import com.camilo.model.Course;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class CourseDao implements CourseDaoLocal {

    @PersistenceContext(unitName = "StudentPU")
    private EntityManager em;

    @Override
    public void addCourse(Course course) {
        em.persist(course);
    }

    @Override
    public void editCourse(Course course) {
        em.merge(course);
    }

    @Override
    public void deleteCourse(int courseId) {
        Course c = getCourse(courseId);
        if (c != null) {
            em.remove(c);
        }
    }

    @Override
    public Course getCourse(int courseId) {
        return em.find(Course.class, courseId);
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Course> getCoursesByStudent(int studentId) {
        return em.createNamedQuery("Course.getByStudent")
                 .setParameter("studentId", studentId)
                 .getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Course> getAllCourses() {
        return em.createNamedQuery("Course.getAll").getResultList();
    }
}
