package com.example.studentapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.example.studentapp.dto.StudentRequestDTO;
import com.example.studentapp.dto.StudentResponseDTO;
import com.example.studentapp.entity.Student;
import com.example.studentapp.exception.StudentNotFoundException;
import com.example.studentapp.mapper.StudentMapper;
import com.example.studentapp.repository.StudentRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // CREATE STUDENT
    public StudentResponseDTO addStudent(StudentRequestDTO request) {

        Student student = StudentMapper.toEntity(request);

        Student savedStudent = repo.save(student);

        return StudentMapper.toResponseDTO(savedStudent);
    }

    // GET ALL STUDENTS
    public Page<StudentResponseDTO> getAll(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort;

        if (direction.equalsIgnoreCase("desc")) {

            sort = Sort.by(sortBy).descending();

        } else {

            sort = Sort.by(sortBy).ascending();
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        return repo.findAll(pageable)
                .map(StudentMapper::toResponseDTO);
    }

    // UPDATE STUDENT
    public StudentResponseDTO update(int id, StudentRequestDTO request) {

        Student existing = findStudentById(id);

        StudentMapper.updateEntityFromDTO(existing, request);

        Student updated = repo.save(existing);

        return StudentMapper.toResponseDTO(updated);
    }

    // DELETE STUDENT
    public void delete(int id) {

        Student existing = findStudentById(id);

        repo.delete(existing);
    }

    // SEARCH STUDENT BY NAME
    public List<StudentResponseDTO> search(String name) {

        List<Student> students = repo.findByNameIgnoreCase(name);

        if (students.isEmpty()) {

            throw new StudentNotFoundException(
                    "No student found with name : " + name
            );
        }

        return students.stream()
                .map(StudentMapper::toResponseDTO)
                .toList();
    }

    // SEARCH STUDENT BY ID
    public StudentResponseDTO searchById(int id) {

        Student student = findStudentById(id);

        return StudentMapper.toResponseDTO(student);
    }

    // ==============================
    // COMMON HELPER METHOD
    // ==============================
    private Student findStudentById(int id) {

        return repo.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id
                        ));
    }

}