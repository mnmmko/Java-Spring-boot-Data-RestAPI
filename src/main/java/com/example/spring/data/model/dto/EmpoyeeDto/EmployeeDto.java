package com.example.spring.data.model.dto.EmpoyeeDto;

import com.example.spring.data.model.entity.Employee.Employee;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {


    private Integer id;
    @NotBlank(message = "الاسم الاول مطلوب")
    private String firstname;
    @NotBlank(message = "الاسم الاخيره مطلوب")
    private String lastname;
    @NotNull(message = "الراتب مطلوب")
    @DecimalMin(value = "5.0", message = "الراتب يجب أن يكون أكبر من 5")
    private Double salary;

    public static EmployeeDto toDto(Employee entity) {
        return EmployeeDto.builder()
                .id(entity.getId())
                .firstname(entity.getFirstname())
                .lastname(entity.getLastname())
                .salary(entity.getSalary())
                .build();
    }

}

