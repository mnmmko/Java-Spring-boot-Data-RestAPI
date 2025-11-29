package com.example.spring.data.model.entity;

import com.example.spring.data.model.dto.EmployeeDto;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "employees")
@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("id")
    private Integer id;
    @JsonProperty("firstName")
    @Column(name = "first_name")
    private String firstname;
    @JsonProperty("lastName")
    @Column(name = "last_name")
    private String lastname;
    @JsonProperty("salary")
    private double salary;

 public Employee toEntity(EmployeeDto employeeDto) {
     return Employee.builder()
             .id(employeeDto.getId())
             .firstname(employeeDto.getFirstname())
             .lastname(employeeDto.getLastname())
             .salary(employeeDto.getSalary())
             .build();
 }
}
