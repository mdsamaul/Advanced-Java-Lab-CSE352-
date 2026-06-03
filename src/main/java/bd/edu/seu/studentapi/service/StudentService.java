package bd.edu.seu.studentapi.service;

import bd.edu.seu.studentapi.model.Student;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;

/*
 * StudentService handles all business logic.
 *
 * Collections used:
 *   - ArrayList  : main student list
 *   - Iterator   : to loop through students
 *   - HashSet    : to find unique departments
 *   - Stack      : to track last 3 added students
 *   - Collections.sort with Comparator : CGPA descending sort
 */
@Service
public class StudentService {

    // Main list to store all students
    private final ArrayList<Student> studentList = new ArrayList<>();

    // Stack to keep track of recently added students (last 3)
    private final Stack<Student> recentStack = new Stack<>();

    // File path for serialization
    private static final String DATA_FILE = "data/students.ser";

    // ─── Add Student ──────────────────────────────────────────────────────────

    public Student addStudent(Student student) {
        studentList.add(student);

        // Push to stack; keep only last 3
        recentStack.push(student);
        if (recentStack.size() > 3) {
            // Remove bottom element so stack never exceeds 3
            recentStack.remove(0);
        }

        return student;
    }

    // ─── View All (using Iterator) ────────────────────────────────────────────

    public List<Student> getAllStudents() {
        List<Student> result = new ArrayList<>();
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            result.add(it.next());
        }
        return result;
    }

    // ─── Sort by ID (Comparable) ──────────────────────────────────────────────

    public List<Student> sortById() {
        List<Student> sorted = new ArrayList<>(studentList);
        Collections.sort(sorted); // uses compareTo from Student
        return sorted;
    }

    // ─── Sort by CGPA descending (Comparator) ────────────────────────────────

    public List<Student> sortByCgpaDesc() {
        List<Student> sorted = new ArrayList<>(studentList);
        sorted.sort(new Comparator<Student>() {
            @Override
            public int compare(Student a, Student b) {
                return Double.compare(b.getCgpa(), a.getCgpa()); // descending
            }
        });
        return sorted;
    }

    // ─── Unique Departments (HashSet) ─────────────────────────────────────────

    public Set<String> getUniqueDepartments() {
        HashSet<String> deptSet = new HashSet<>();
        for (Student s : studentList) {
            deptSet.add(s.getDepartment());
        }
        return deptSet;
    }

    // ─── Stack Operations ─────────────────────────────────────────────────────

    public List<Student> getRecentStudents() {
        return new ArrayList<>(recentStack);
    }

    public Student peekRecentStudent() {
        if (recentStack.isEmpty()) return null;
        return recentStack.peek();
    }

    public Student popRecentStudent() {
        if (recentStack.isEmpty()) return null;
        return recentStack.pop();
    }

    // ─── Serialization (save to file) ────────────────────────────────────────

    public String saveToFile() {
        // Make sure the data directory exists
        File dir = new File("data");
        if (!dir.exists()) dir.mkdirs();

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(DATA_FILE))) {
            oos.writeObject(studentList);
            return "Saved " + studentList.size() + " student(s) to " + DATA_FILE;
        } catch (IOException e) {
            return "Save failed: " + e.getMessage();
        }
    }

    // ─── Deserialization (load from file) ─────────────────────────────────────

    @SuppressWarnings("unchecked")
    public String loadFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return "File not found: " + DATA_FILE + ". Please save first.";
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(DATA_FILE))) {
            ArrayList<Student> loaded = (ArrayList<Student>) ois.readObject();
            studentList.clear();
            studentList.addAll(loaded);
            return "Loaded " + studentList.size() + " student(s) from file.";
        } catch (IOException | ClassNotFoundException e) {
            return "Load failed: " + e.getMessage();
        }
    }
}
