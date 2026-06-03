package bd.edu.seu.studentapi.controller;

import bd.edu.seu.studentapi.model.Student;
import bd.edu.seu.studentapi.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // POST /api/students — add a new student
    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {
        Student saved = studentService.addStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/students — view all students (Iterator used internally)
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // GET /api/students/sort/id — sort by ID using Comparable
    @GetMapping("/sort/id")
    public ResponseEntity<List<Student>> sortById() {
        return ResponseEntity.ok(studentService.sortById());
    }

    // GET /api/students/sort/cgpa — sort by CGPA descending using Comparator
    @GetMapping("/sort/cgpa")
    public ResponseEntity<List<Student>> sortByCgpa() {
        return ResponseEntity.ok(studentService.sortByCgpaDesc());
    }

    // GET /api/students/departments — unique departments via HashSet
    @GetMapping("/departments")
    public ResponseEntity<Set<String>> getDepartments() {
        return ResponseEntity.ok(studentService.getUniqueDepartments());
    }

    // GET /api/students/recent — last 3 added students from Stack
    @GetMapping("/recent")
    public ResponseEntity<List<Student>> getRecentStudents() {
        return ResponseEntity.ok(studentService.getRecentStudents());
    }

    // GET /api/students/recent/peek — peek top of stack
    @GetMapping("/recent/peek")
    public ResponseEntity<?> peekRecent() {
        Student s = studentService.peekRecentStudent();
        if (s == null) return ResponseEntity.ok("Stack is empty.");
        return ResponseEntity.ok(s);
    }

    // POST /api/students/recent/pop — pop from stack
    @PostMapping("/recent/pop")
    public ResponseEntity<?> popRecent() {
        Student s = studentService.popRecentStudent();
        if (s == null) return ResponseEntity.ok("Stack is empty.");
        return ResponseEntity.ok(s);
    }

    // POST /api/students/save — serialize to file
    @PostMapping("/save")
    public ResponseEntity<String> saveToFile() {
        return ResponseEntity.ok(studentService.saveToFile());
    }

    // POST /api/students/load — deserialize from file
    @PostMapping("/load")
    public ResponseEntity<String> loadFromFile() {
        return ResponseEntity.ok(studentService.loadFromFile());
    }
}
