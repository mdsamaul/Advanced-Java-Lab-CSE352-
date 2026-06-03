package bd.edu.seu.studentapi.model;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;

/*
 * Student entity class.
 * Implements Comparable to allow natural ordering by student ID.
 * Implements Serializable so we can save/load from file using Java I/O.
 */
public class Student implements Comparable<Student>, Serializable {

    // serialVersionUID is required for Serializable classes
    private static final long serialVersionUID = 1L;

    @NotNull(message = "ID is required")
    private Integer studentId;

    @NotBlank(message = "Name cannot be empty")
    private String fullName;

    @NotBlank(message = "Department cannot be empty")
    private String department;

    @NotNull(message = "CGPA is required")
    @DecimalMin(value = "0.0", message = "CGPA must be at least 0.0")
    @DecimalMax(value = "4.0", message = "CGPA cannot exceed 4.0")
    private Double cgpa;

    // Default constructor needed for JSON deserialization
    public Student() {}

    public Student(Integer studentId, String fullName, String department, Double cgpa) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.department = department;
        this.cgpa = cgpa;
    }

    // Comparable: sort by studentId ascending
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.studentId, other.studentId);
    }

    // Getters and Setters
    public Integer getStudentId() { return studentId; }
    public void setStudentId(Integer studentId) { this.studentId = studentId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Double getCgpa() { return cgpa; }
    public void setCgpa(Double cgpa) { this.cgpa = cgpa; }

    @Override
    public String toString() {
        return "Student{id=" + studentId + ", name='" + fullName + "', dept='" + department + "', cgpa=" + cgpa + "}";
    }
}
