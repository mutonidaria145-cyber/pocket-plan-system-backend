package com.pocketplan.controller;


import com.pocketplan.model.Student;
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

  
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public ResponseEntity<String> save(@RequestBody Student student) {
        String message = studentService.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @RequestMapping(value = "/all", method = RequestMethod.GET)
    public ResponseEntity<List<Student>> findAll() {
        List<Student> students = studentService.findAll();
        return ResponseEntity.ok(students);
    }

   
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<?> findById(@PathVariable UUID id) {
        Optional<Student> student = studentService.findById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The student with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Student student) {
        String message = studentService.update(id, student);
        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else {
            return ResponseEntity.ok(message);
        }
    }

    @RequestMapping(value = "/delete/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = studentService.delete(id);
        if (message.contains("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else {
            return ResponseEntity.ok(message);
        }
    }

    @RequestMapping(value = "/by-last-name", method = RequestMethod.GET)
    public ResponseEntity<List<Student>> byLastName(@RequestParam String lastName) {
        List<Student> students = studentService.findByLastName(lastName);
        return ResponseEntity.ok(students);
    }

    @RequestMapping(value = "/of-wallet/{walletId}", method = RequestMethod.GET)
    public ResponseEntity<?> ofWallet(@PathVariable UUID walletId) {
        if (!studentService.walletExists(walletId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The wallet with that id does not exist");
        } else {
            List<Student> students = studentService.findByWalletId(walletId);
            return ResponseEntity.ok(students);
        }
    }
}