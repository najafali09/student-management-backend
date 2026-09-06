package com.example.studentapp.mapper;

import com.example.studentapp.dto.StudentRequestDTO;
import com.example.studentapp.dto.StudentResponseDTO;
import com.example.studentapp.entity.Student;

public class StudentMapper {
    // RequestDTO ko Entity mein convert karta hai
    public static Student toEntity(StudentRequestDTO request) {

        Student student = new Student();

        student.setName(request.getName());
        student.setAge(request.getAge());

        return student;
    }

    // Entity ko ResponseDTO mein convert karta hai
    public static StudentResponseDTO toResponseDTO(Student student) {

        StudentResponseDTO response = new StudentResponseDTO();

        response.setId(student.getId());
        response.setName(student.getName());
        response.setAge(student.getAge());

        return response;
    }

    // Existing Student Entity ko request ke data se update karta hai
    public static void updateEntityFromDTO(
            Student existing,
            StudentRequestDTO request) {

        existing.setName(request.getName());
        existing.setAge(request.getAge());
    }
}
