package com.camilo.model;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "COURSE")
@NamedQueries({
    @NamedQuery(name = "Course.getAll",
                query = "SELECT c FROM Course c"),
    @NamedQuery(name = "Course.getByStudent",
                query = "SELECT c FROM Course c WHERE c.student.studentId = :studentId")
})
public class Course implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "COURSE_ID")
    private int courseId;

    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

    @Column(name = "CREDITOS", nullable = false)
    private int creditos;

    // Relacion ManyToOne -> cada curso pertenece a un estudiante
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "STUDENT_ID", nullable = false)
    private Student student;

    public Course() {
    }

    public Course(String nombre, int creditos, Student student) {
        this.nombre   = nombre;
        this.creditos = creditos;
        this.student  = student;
    }

    public int getCourseId()             { return courseId; }
    public void setCourseId(int id)      { this.courseId = id; }

    public String getNombre()            { return nombre; }
    public void setNombre(String n)      { this.nombre = n; }

    public int getCreditos()             { return creditos; }
    public void setCreditos(int c)       { this.creditos = c; }

    public Student getStudent()          { return student; }
    public void setStudent(Student s)    { this.student = s; }
}
