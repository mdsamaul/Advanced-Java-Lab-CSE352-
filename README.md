# Student Management REST API
**CSE352 – Advanced Java Lab | Assignment 1**
**Student:** Md. Samaul Islam | **University:** Southeast University

---

## Project Overview

A Spring Boot REST API that demonstrates Java Collections Framework, Comparable & Comparator, Iterator, HashSet, Stack, and Java I/O Serialization — all testable via Postman.

---

## Prerequisites

- Java 17+
- Maven 3.6+

Check with:
```bash
java -version
mvn -version
```

---

## How to Run

**Step 1: Extract the zip**
```bash
unzip student-api.zip
cd student-api
```

**Step 2: Run the app**
```bash
mvn spring-boot:run
```

App starts at: `http://localhost:8081`

Swagger UI: `http://localhost:8081/swagger-ui.html`

---

## API Endpoints & Postman Test Flow

### 1. Add a Student
```
POST http://localhost:8081/api/students
Content-Type: application/json
```
Request body example:
```json
{ "studentId": 101, "fullName": "Md. Samaul Islam", "department": "CSE", "cgpa": 3.85 }
```
Add at least 4 students with different departments and CGPAs before testing other endpoints.

More examples:
```json
{ "studentId": 103, "fullName": "Md. Arafat Rahman", "department": "CSE", "cgpa": 3.72 }
{ "studentId": 105, "fullName": "Md. Rakib Hossain", "department": "EEE", "cgpa": 3.50 }
{ "studentId": 102, "fullName": "Farhan Ahmed", "department": "BBA", "cgpa": 3.91 }
```

---

### 2. View All Students (Iterator)
```
GET http://localhost:8081/api/students
```
Internally uses `Iterator<Student>` to traverse the ArrayList.

---

### 3. Sort by ID (Comparable)
```
GET http://localhost:8081/api/students/sort/id
```
Uses `Collections.sort()` which calls `compareTo()` implemented in `Student` class.

---

### 4. Sort by CGPA Descending (Comparator)
```
GET http://localhost:8081/api/students/sort/cgpa
```
Uses an anonymous `Comparator` with `Double.compare(b.getCgpa(), a.getCgpa())`.

---

### 5. Unique Departments (HashSet)
```
GET http://localhost:8081/api/students/departments
```
Returns only distinct department names using `HashSet<String>`.

---

### 6. Last 3 Added Students (Stack)
```
GET http://localhost:8081/api/students/recent
```
Returns the 3 most recently added students from the `Stack`.

---

### 7. Peek Top of Stack
```
GET http://localhost:8081/api/students/recent/peek
```
Returns the most recently added student without removing it.

---

### 8. Pop from Stack
```
POST http://localhost:8081/api/students/recent/pop
```
Returns and removes the most recently added student from the stack.

---

### 9. Save to File (Serialization)
```
POST http://localhost:8081/api/students/save
```
Serializes the `ArrayList<Student>` to `data/students.ser` using `ObjectOutputStream`.

---

### 10. Load from File (Deserialization)
```
POST http://localhost:8081/api/students/load
```
Deserializes students from `data/students.ser` using `ObjectInputStream` and restores the in-memory list.

> **Test tip:** After calling `/save`, restart the app, then call `/load` — you will get back all previously saved students.

---

## Report: Byte Streams vs Character Streams

### Byte Streams
Byte streams handle raw binary data, reading and writing 8-bit bytes. They are used for non-text data like images, audio files, and serialized objects.

**Key classes:** `FileInputStream`, `FileOutputStream`, `ObjectInputStream`, `ObjectOutputStream`

**Example — writing bytes to a file:**
```java
FileOutputStream fos = new FileOutputStream("output.dat");
fos.write(65); // writes byte value 65 (letter 'A')
fos.close();
```

**This project uses byte streams** in the serialization feature:
```java
ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data/students.ser"));
oos.writeObject(studentList); // saves the entire ArrayList as binary
```

---

### Character Streams
Character streams handle text data using 16-bit Unicode characters. They are ideal for reading and writing `.txt` files, CSV files, or any human-readable content.

**Key classes:** `FileReader`, `FileWriter`, `BufferedReader`, `BufferedWriter`

**Example — writing text to a file:**
```java
FileWriter fw = new FileWriter("notes.txt");
fw.write("Hello, this is a text file.");
fw.close();
```

---

### Comparison Table

| Feature           | Byte Stream                    | Character Stream              |
|-------------------|--------------------------------|-------------------------------|
| Data unit         | 8-bit byte                     | 16-bit Unicode character      |
| Used for          | Binary data, serialized objects| Text files, CSV, log files    |
| Key classes       | InputStream, OutputStream      | Reader, Writer                |
| Example classes   | FileInputStream, ObjectOutputStream | FileReader, BufferedWriter |
| Encoding-aware    | No                             | Yes (handles Unicode properly)|

---

### Why Serialization Uses Byte Streams

Java object serialization converts an object into a binary byte sequence. This binary format cannot be represented as plain text characters, so `ObjectOutputStream` (a byte stream) is the correct choice. Using a character stream here would corrupt the binary data.

---

## Project Structure

```
student-api/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/bd/edu/seu/studentapi/
        │   ├── StudentApiApplication.java
        │   ├── controller/
        │   │   └── StudentController.java
        │   ├── model/
        │   │   └── Student.java
        │   └── service/
        │       └── StudentService.java
        └── resources/
            └── application.properties
```
"# Advanced-Java-Lab-CSE352-" 
