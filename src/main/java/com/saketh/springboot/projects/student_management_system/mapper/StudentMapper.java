package com.saketh.springboot.projects.student_management_system.mapper;

import com.saketh.springboot.projects.student_management_system.dto.StudentDto;
import com.saketh.springboot.projects.student_management_system.entity.Student;

/**
 * Mapper class - Student JPA entity -> Student DTO
 * vice versa
 */
public class StudentMapper {

    public static StudentDto mapToStudentDto(Student student){

        StudentDto studenDto = new StudentDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhoneNumber(),
                student.getDepartment()
        );
        return studenDto;
    }

    public static Student mapToStudent(StudentDto studentDto){

        Student student = new Student(
                studentDto.getId(),
                studentDto.getFirstName(),
                studentDto.getLastName(),
                studentDto.getEmail(),
                studentDto.getPhoneNumber(),
                studentDto.getDepartment()
        );
        return student;
    }
}
