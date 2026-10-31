package com.pocketplan.service;




import com.pocketplan.model.Student;
import com.pocketplan.repository.StudentRepository;

import com.pocketplan.repository.WalletRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final WalletRepository walletRepository;

    public StudentService(StudentRepository studentRepository, WalletRepository walletRepository) {
        this.studentRepository = studentRepository;
        this.walletRepository = walletRepository;
    }

    public String save(Student student) {
        studentRepository.save(student);
        return "Student saved successfully";
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Optional<Student> findById(UUID id) {
        return studentRepository.findById(id);
    }

    public String update(UUID id, Student updatedStudent) {
        Optional<Student> existing = studentRepository.findById(id);
        if (existing.isPresent()) {
            Student student = existing.get();
           
            student.setFirstName(updatedStudent.getFirstName());
            student.setLastName(updatedStudent.getLastName());
           
            student.setPhone(updatedStudent.getPhone());
            student.setEmail(updatedStudent.getEmail());
            studentRepository.save(student);
            return "Student updated successfully";
        } else {
            return "The student with that id does not exist";
        }
    }

    public String delete(UUID id) {
        if (studentRepository.existsById(id)) {
      
            studentRepository.deleteById(id);
            return "Student deleted successfully";
        } else {
            return "The student with that id does not exist";
        }
    }

    public List<Student> findByLastName(String lastName) {
        return studentRepository.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }

  
    public boolean walletExists(UUID walletId) {
        return walletRepository.existsById(walletId);
    }

    public List<Student> findByWalletId(UUID walletId) {
        return studentRepository.findByWalletId(walletId);
    }
}