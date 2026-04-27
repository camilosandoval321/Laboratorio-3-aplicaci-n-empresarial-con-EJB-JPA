package com.camilo.controller;

import com.camilo.dao.StudentDaoLocal;
import com.camilo.model.Student;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "StudentServlet", urlPatterns = {"/StudentServlet"})
public class StudentServlet extends HttpServlet {

    @EJB
    private StudentDaoLocal studentDao;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // --- studentId ---
        String studentIdStr = request.getParameter("studentId");
        int studentId = 0;
        if (studentIdStr != null && !studentIdStr.trim().isEmpty()) {
            studentId = Integer.parseInt(studentIdStr.trim());
        }

        // --- campos texto ---
        String firstName = request.getParameter("firstName");
        String lastName  = request.getParameter("lastName");

        String yearLevelStr = request.getParameter("yearLevel");
        int yearLevel = 0;
        if (yearLevelStr != null && !yearLevelStr.trim().isEmpty()) {
            yearLevel = Integer.parseInt(yearLevelStr.trim());
        }

        // --- fechaIngreso ---
        Date fechaIngreso = null;
        String fechaStr = request.getParameter("fechaIngreso");
        if (fechaStr != null && !fechaStr.trim().isEmpty()) {
            try {
                fechaIngreso = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr.trim());
            } catch (ParseException ex) {
                Logger.getLogger(StudentServlet.class.getName())
                      .log(Level.WARNING, "Fecha invalida: " + fechaStr, ex);
            }
        }

        Student student = new Student(studentId, firstName, lastName, yearLevel, fechaIngreso);
        Student searchedStudent = null; // estudiante encontrado en Search (con sus cursos)

        if ("Add".equalsIgnoreCase(action)) {
            studentDao.AddStudent(student);

        } else if ("Edit".equalsIgnoreCase(action)) {
            studentDao.EditStudent(student);

        } else if ("Delete".equalsIgnoreCase(action)) {
            studentDao.DeleteStudent(studentId);
            student = new Student();

        } else if ("Search".equalsIgnoreCase(action)) {
            Student found = studentDao.getStudent(studentId);
            if (found != null) {
                student = found;
                searchedStudent = found; // se mostraran sus cursos en el JSP
            }
        }

        request.setAttribute("student",         student);
        request.setAttribute("searchedStudent", searchedStudent); // null si no es Search
        request.setAttribute("allStudents",     studentDao.GetAllStudents());
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }
}
