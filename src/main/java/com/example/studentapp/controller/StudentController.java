package com.example.studentapp.controller;

import com.example.studentapp.dto.ApiResponseDTO;
import com.example.studentapp.dto.StudentRequestDTO;
import com.example.studentapp.dto.StudentResponseDTO;
import com.example.studentapp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = {
        "http://127.0.0.1:5500",
        "http://localhost:5500"
})
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // CREATE STUDENT
    @PostMapping
    public ResponseEntity<ApiResponseDTO> addStudent(
            @Valid @RequestBody StudentRequestDTO request) {

        StudentResponseDTO student = service.addStudent(request);

        ApiResponseDTO response = new ApiResponseDTO(
                true,
                "Student Added Successfully",
                student
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET ALL STUDENTS WITH PAGINATION AND SORTING
    @GetMapping
    public ResponseEntity<ApiResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        ApiResponseDTO response = new ApiResponseDTO(
                true,
                "Students Retrieved Successfully",
                service.getAll(page, size, sortBy, direction)
        );

        return ResponseEntity.ok(response);
    }

    // UPDATE STUDENT
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> updateStudent(
            @PathVariable int id,
            @Valid @RequestBody StudentRequestDTO request) {

        StudentResponseDTO student = service.update(id, request);

        ApiResponseDTO response = new ApiResponseDTO(
                true,
                "Student Updated Successfully",
                student
        );

        return ResponseEntity.ok(response);
    }

    // DELETE STUDENT
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> deleteStudent(
            @PathVariable int id) {

        service.delete(id);

        ApiResponseDTO response = new ApiResponseDTO(
                true,
                "Student Deleted Successfully",
                null
        );

        return ResponseEntity.ok(response);
    }

    // SEARCH STUDENTS BY NAME
    @GetMapping("/search/name/{name}")
    public ResponseEntity<ApiResponseDTO> searchByName(
            @PathVariable String name) {

        ApiResponseDTO response = new ApiResponseDTO(
                true,
                "Students Retrieved Successfully",
                service.search(name)
        );

        return ResponseEntity.ok(response);
    }

    // SEARCH STUDENT BY ID
    @GetMapping("/search/id/{id}")
    public ResponseEntity<ApiResponseDTO> searchById(
            @PathVariable int id) {

        ApiResponseDTO response = new ApiResponseDTO(
                true,
                "Student Retrieved Successfully",
                service.searchById(id)
        );

        return ResponseEntity.ok(response);
    }
}