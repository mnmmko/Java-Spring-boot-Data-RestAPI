package com.example.spring.data.model.entity.Employee;

import com.example.spring.data.model.dto.EmpoyeeDto.EmployeeDto;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    private Integer id;

    @Column(name = "first_name")
    @NotBlank(message = "الاسم الاول مطلوب")
    private String firstname;
    @NotBlank(message = "الاسم الاخير مطلوب")

    @Column(name = "last_name")
    private String lastname;

    @NotNull(message = "الراتب مطلوب")
    @DecimalMin(value = "5.0", message = "الراتب يجب أن يكون أكبر من 5")
    private double salary;

 public static Employee toEntity(EmployeeDto employeeDto) {
     return Employee.builder()
             .id(employeeDto.getId())
             .firstname(employeeDto.getFirstname())
             .lastname(employeeDto.getLastname())
             .salary(employeeDto.getSalary())
             .build();
 }
}
