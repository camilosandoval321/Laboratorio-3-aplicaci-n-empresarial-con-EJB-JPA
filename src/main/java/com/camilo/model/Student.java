package com.camilo.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "STUDENT")
@NamedQueries(
    @NamedQuery(name = "Student.getAll", query = "SELECT e FROM Student e"))
public class Student implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "STUDENT_ID")
    private int studentId;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

    @Column(name = "YEAR_LEVEL")
    private int yearLevel;

    @Temporal(TemporalType.DATE)
    @Column(name = "FECHA_INGRESO")
    private Date fechaIngreso;

    // EAGER para que los cursos se carguen junto con el estudiante
    // CascadeType.ALL: si se borra el estudiante, se borran sus cursos
    @OneToMany(mappedBy = "student",
               fetch    = FetchType.EAGER,
               cascade  = CascadeType.ALL,
               orphanRemoval = true)
    private List<Course> courses = new ArrayList<>();

    public Student() {
    }

    public Student(int studentId, String firstName, String lastName,
                   int yearLevel, Date fechaIngreso) {
        this.studentId   = studentId;
        this.firstName   = firstName;
        this.lastName    = lastName;
        this.yearLevel   = yearLevel;
        this.fechaIngreso = fechaIngreso;
    }

    /** Semestre actual calculado desde fechaIngreso (cada 6 meses = 1 semestre). */
    public int getSemestreActual() {
        if (fechaIngreso == null) return 0;
        Calendar ingreso = Calendar.getInstance();
        ingreso.setTime(fechaIngreso);
        Calendar ahora = Calendar.getInstance();
        int totalMeses = (ahora.get(Calendar.YEAR)  - ingreso.get(Calendar.YEAR))  * 12
                       + (ahora.get(Calendar.MONTH) - ingreso.get(Calendar.MONTH));
        int semestre = (totalMeses / 6) + 1;
        return semestre < 1 ? 1 : semestre;
    }

    /** Total de creditos de todos los cursos del estudiante. */
    public int getTotalCreditos() {
        int total = 0;
        for (Course c : courses) {
            total += c.getCreditos();
        }
        return total;
    }

    // --- Getters / Setters ---
    public int getStudentId()                    { return studentId; }
    public void setStudentId(int id)             { this.studentId = id; }

    public String getFirstName()                 { return firstName; }
    public void setFirstName(String fn)          { this.firstName = fn; }

    public String getLastName()                  { return lastName; }
    public void setLastName(String ln)           { this.lastName = ln; }

    public int getYearLevel()                    { return yearLevel; }
    public void setYearLevel(int yl)             { this.yearLevel = yl; }

    public Date getFechaIngreso()                { return fechaIngreso; }
    public void setFechaIngreso(Date fi)         { this.fechaIngreso = fi; }

    public List<Course> getCourses()             { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
}
