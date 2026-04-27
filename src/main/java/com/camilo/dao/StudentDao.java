package com.camilo.dao;

import com.camilo.model.Student;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class StudentDao implements StudentDaoLocal {

    @PersistenceContext(unitName = "StudentPU")
    private EntityManager em;

    @Override
    public void AddStudent(Student student) {
        em.persist(student);
    }

    @Override
    public void EditStudent(Student student) {
        em.merge(student);
    }

    @Override
    public void DeleteStudent(int studentId) {
        Student s = getStudent(studentId);
        if (s != null) {
            em.remove(s);
        }
    }

    @Override
    public Student getStudent(int studentId) {
        return em.find(Student.class, studentId);
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Student> GetAllStudents() {
        return em.createNamedQuery("Student.getAll").getResultList();
    }
}
