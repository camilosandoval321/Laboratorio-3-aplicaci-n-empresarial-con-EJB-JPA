<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Student Information</title>
</head>
<body>

<h1>Student Information</h1>

<a href="StudentServlet">Estudiantes</a> | <a href="cursos.jsp">Cursos</a>

<form action="./StudentServlet" method="POST">
    <table>
        <tr>
            <td colspan="2">
                <input type="submit" name="action" value="Add"/>
                <input type="submit" name="action" value="Edit"/>
                <input type="submit" name="action" value="Delete"/>
                <input type="submit" name="action" value="Search"/>
            </td>
        </tr>
        <tr>
            <td>Student Id</td>
            <td><input type="text" name="studentId" value="${student.studentId}"/></td>
        </tr>
        <tr>
            <td>First Name</td>
            <td><input type="text" name="firstName" value="${student.firstName}"/></td>
        </tr>
        <tr>
            <td>Last Name</td>
            <td><input type="text" name="lastName"  value="${student.lastName}"/></td>
        </tr>
        <tr>
            <td>Year Level</td>
            <td><input type="text" name="yearLevel" value="${student.yearLevel}"/></td>
        </tr>
        <tr>
            <td>Fecha Ingreso</td>
            <td>
                <fmt:formatDate value="${student.fechaIngreso}" pattern="yyyy-MM-dd" var="fechaFmt"/>
                <input type="text" name="fechaIngreso" placeholder="yyyy-MM-dd" value="${fechaFmt}"/>
            </td>
        </tr>
    </table>
</form>

<br/>

<!-- Tabla de todos los estudiantes -->
<table border="1">
    <tr>
        <th>ID</th>
        <th>First Name</th>
        <th>Last Name</th>
        <th>Year Level</th>
        <th>Fecha Ingreso</th>
        <th>Semestre Actual</th>
        <th>Cursos</th>
    </tr>
    <c:forEach items="${allStudents}" var="stud">
        <tr>
            <td>${stud.studentId}</td>
            <td>${stud.firstName}</td>
            <td>${stud.lastName}</td>
            <td>${stud.yearLevel}</td>
            <td><fmt:formatDate value="${stud.fechaIngreso}" pattern="yyyy-MM-dd"/></td>
            <td>${stud.semestreActual}</td>
            <td><a href="CourseServlet?studentId=${stud.studentId}">Ver cursos</a></td>
        </tr>
    </c:forEach>
</table>

<!-- Cursos del estudiante buscado (solo aparece al hacer Search) -->
<c:if test="${not empty searchedStudent}">
    <br/>
    <h3>Cursos de: ${searchedStudent.firstName} ${searchedStudent.lastName}</h3>

    <c:choose>
        <c:when test="${empty searchedStudent.courses}">
            <p>Este estudiante no tiene cursos registrados.
               <a href="CourseServlet?studentId=${searchedStudent.studentId}">Agregar cursos</a>
            </p>
        </c:when>
        <c:otherwise>
            <table border="1">
                <tr>
                    <th>ID Curso</th>
                    <th>Nombre</th>
                    <th>Creditos</th>
                </tr>
                <c:set var="totalCreditos" value="${0}"/>
                <c:forEach items="${searchedStudent.courses}" var="c">
                    <c:set var="totalCreditos" value="${totalCreditos + c.creditos}"/>
                    <tr>
                        <td>${c.courseId}</td>
                        <td>${c.nombre}</td>
                        <td>${c.creditos}</td>
                    </tr>
                </c:forEach>
                <tr>
                    <td colspan="2"><b>Total Creditos</b></td>
                    <td><b>${totalCreditos}</b></td>
                </tr>
            </table>
            <br/>
            <a href="CourseServlet?studentId=${searchedStudent.studentId}">Gestionar cursos &rarr;</a>
        </c:otherwise>
    </c:choose>
</c:if>

</body>
</html>
