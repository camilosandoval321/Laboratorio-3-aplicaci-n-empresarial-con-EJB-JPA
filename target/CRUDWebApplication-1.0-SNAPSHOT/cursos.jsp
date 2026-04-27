<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Cursos</title>
</head>
<body>

<h1>Cursos</h1>

<a href="StudentServlet">Estudiantes</a> | <a href="cursos.jsp">Cursos</a>

<br/><br/>

<c:choose>
    <c:when test="${not empty currentStudent}">

        <p>
            <b>Estudiante:</b> ${currentStudent.firstName} ${currentStudent.lastName}
            &nbsp;|&nbsp;
            <b>ID:</b> ${currentStudent.studentId}
            &nbsp;|&nbsp;
            <b>Semestre:</b> ${currentStudent.semestreActual}
        </p>

        <!-- Formulario CRUD de cursos -->
        <form action="./CourseServlet" method="POST">
            <input type="hidden" name="studentId" value="${studentId}"/>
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
                    <td>Course Id</td>
                    <td><input type="text" name="courseId" value="${course.courseId}"/></td>
                </tr>
                <tr>
                    <td>Nombre del Curso</td>
                    <td><input type="text" name="nombre" value="${course.nombre}"/></td>
                </tr>
                <tr>
                    <td>Creditos</td>
                    <td><input type="text" name="creditos" value="${course.creditos}"/></td>
                </tr>
            </table>
        </form>

        <br/>

        <!-- Tabla de cursos del estudiante -->
        <h3>Cursos de ${currentStudent.firstName} ${currentStudent.lastName}</h3>

        <c:choose>
            <c:when test="${empty courseList}">
                <p>Este estudiante no tiene cursos. Usa el formulario de arriba para agregar.</p>
            </c:when>
            <c:otherwise>
                <table border="1">
                    <tr>
                        <th>ID Curso</th>
                        <th>Nombre</th>
                        <th>Creditos</th>
                    </tr>
                    <%-- Sumar creditos desde courseList (siempre fresco desde BD) --%>
                    <c:set var="totalCreditos" value="${0}"/>
                    <c:forEach items="${courseList}" var="c">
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
            </c:otherwise>
        </c:choose>

    </c:when>
    <c:otherwise>
        <p>
            No hay estudiante seleccionado.
            Ir a <a href="StudentServlet">Estudiantes</a>, busca uno y usa "Ver cursos".
        </p>
    </c:otherwise>
</c:choose>

</body>
</html>
