/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionLocal.java to edit this template
 */
package com.camilo.dao;

import com.camilo.model.Student;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author sebas
 */
@Local
public interface StudentDaoLocal {

    void AddStudent(Student student);

    void EditStudent(Student student);

    void DeleteStudent(int StudentId);

    Student getStudent(int StudentId);

    List<Student> GetAllStudents();

}
