package com.saketh.springboot.projects.student_management_system.service.impl;

import com.saketh.springboot.projects.student_management_system.dto.StudentDto;
import com.saketh.springboot.projects.student_management_system.entity.Student;
import com.saketh.springboot.projects.student_management_system.mapper.StudentMapper;
import com.saketh.springboot.projects.student_management_system.respository.StudentRepository;
import com.saketh.springboot.projects.student_management_system.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private StudentRepository studentRepository;

    //DI

    public StudentServiceImpl(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }
    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();

        // convert Student JPA entity to Student DTO
        List<StudentDto> studentDtos = students.stream()
                .map((student) -> StudentMapper.mapToStudentDto(student))
                .collect(Collectors.toList()) ;

        return studentDtos;
    }

    // Inorder to save student data into DB table, we need student JPA entity
    @Override
    public void createStudent(StudentDto studentDto) {

        Student student = StudentMapper.mapToStudent(studentDto);
        studentRepository.save(student);
    }

    @Override
    public StudentDto getStudentById(Long studentId) {

        Student student = studentRepository.findById(studentId).get();
        StudentDto studentDto = StudentMapper.mapToStudentDto(student);
        return studentDto;
    }

    @Override
    public void updateStudent(StudentDto studentDto) {

        Student student = studentRepository.findById(studentDto.getId())
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        student.setFirstName(studentDto.getFirstName());
        student.setLastName(studentDto.getLastName());
        student.setEmail(studentDto.getEmail());
        student.setPhoneNumber(studentDto.getPhoneNumber());
        student.setDepartment(studentDto.getDepartment());

        studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long studentId) {

        studentRepository.deleteById(studentId);

    }
}
