package com.camilo.controller;

import com.camilo.dao.CourseDaoLocal;
import com.camilo.dao.StudentDaoLocal;
import com.camilo.model.Course;
import com.camilo.model.Student;
import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "CourseServlet", urlPatterns = {"/CourseServlet"})
public class CourseServlet extends HttpServlet {

    @EJB
    private CourseDaoLocal courseDao;

    @EJB
    private StudentDaoLocal studentDao;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // --- courseId ---
        String courseIdStr = request.getParameter("courseId");
        int courseId = 0;
        if (courseIdStr != null && !courseIdStr.trim().isEmpty()) {
            courseId = Integer.parseInt(courseIdStr.trim());
        }

        // --- studentId (para saber a que estudiante pertenece el curso) ---
        String studentIdStr = request.getParameter("studentId");
        int studentId = 0;
        if (studentIdStr != null && !studentIdStr.trim().isEmpty()) {
            studentId = Integer.parseInt(studentIdStr.trim());
        }

        String nombre   = request.getParameter("nombre");
        String creditosStr = request.getParameter("creditos");
        int creditos = 0;
        if (creditosStr != null && !creditosStr.trim().isEmpty()) {
            creditos = Integer.parseInt(creditosStr.trim());
        }

        Course course = new Course();

        if ("Add".equalsIgnoreCase(action)) {
            Student student = studentDao.getStudent(studentId);
            if (student != null) {
                course = new Course(nombre, creditos, student);
                courseDao.addCourse(course);
            }

        } else if ("Edit".equalsIgnoreCase(action)) {
            course = courseDao.getCourse(courseId);
            if (course != null) {
                course.setNombre(nombre);
                course.setCreditos(creditos);
                courseDao.editCourse(course);
            }

        } else if ("Delete".equalsIgnoreCase(action)) {
            course = courseDao.getCourse(courseId);
            if (course != null) {
                studentId = course.getStudent().getStudentId(); // mantener studentId para redirigir
                courseDao.deleteCourse(courseId);
                course = new Course();
            }

        } else if ("Search".equalsIgnoreCase(action)) {
            course = courseDao.getCourse(courseId);
            if (course != null) {
                studentId = course.getStudent().getStudentId();
            }
        }

        // Cargar datos para la vista
        Student currentStudent = studentDao.getStudent(studentId);
        request.setAttribute("course",        course);
        request.setAttribute("currentStudent", currentStudent);
        request.setAttribute("courseList",    courseDao.getCoursesByStudent(studentId));
        request.setAttribute("studentId",     studentId);
        request.getRequestDispatcher("cursos.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }
}
