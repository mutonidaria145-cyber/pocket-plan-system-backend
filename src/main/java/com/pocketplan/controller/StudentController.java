package com.pocketplan.controller;


import com.pocketplan.domain.Student;
import com.pocketplan.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Student student) {
        String message = studentService.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Student>> findAll() {
        List<Student> students = studentService.findAll();
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable UUID id) {
        Optional<Student> student = studentService.findById(id);
        if (student.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The student with that id does not exist");
        }
        return ResponseEntity.ok(student.get());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Student student) {
        String message = studentService.update(id, student);
        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = studentService.delete(id);
        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @GetMapping("/by-last-name")
    public ResponseEntity<List<Student>> byLastName(@RequestParam String lastName) {
        List<Student> students = studentService.findByLastName(lastName);
        return ResponseEntity.ok(students);
    }

    @GetMapping("/of-wallet/{walletId}")
    public ResponseEntity<?> ofWallet(@PathVariable UUID walletId) {
        if (!studentService.walletExists(walletId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The wallet with that id does not exist");
        }
        List<Student> students = studentService.findByWalletId(walletId);
        return ResponseEntity.ok(students);
    }
}