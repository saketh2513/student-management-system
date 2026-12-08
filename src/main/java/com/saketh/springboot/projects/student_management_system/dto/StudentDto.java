package com.saketh.springboot.projects.student_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * We need to have StudentDto class as a model class (MVC) to transfer the data b/w
 * View Layer to Controller Layer.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {
    private Long id;
    @NotEmpty(message = "First Name should not be empty")
    private String firstName;
    @NotEmpty(message = "Last Name should not be empty")
    private String lastName;
    @NotEmpty(message = "Email id should not be empty")
    @Email
    private String email;
    @NotEmpty(message = "Phone Number should not be empty")
    private String phoneNumber;
    @NotEmpty(message = "Department should not be empty")
    private String department;
}
