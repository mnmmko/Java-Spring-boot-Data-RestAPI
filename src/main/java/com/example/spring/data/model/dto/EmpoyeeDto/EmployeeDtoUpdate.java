package com.example.spring.data.model.dto.EmpoyeeDto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDtoUpdate {

    @Size(min = 3, message = "الاسم يجب أن يكون 3 أحرف على الأقل")
    private String firstname;
    @Size(min = 3, message = "الاسم الأخير يجب أن يكون 3 أحرف على الأقل")
    private String lastname;

    @DecimalMin(value = "5.0", message = "الراتب يجب أن يكون أكبر من 5")
    private Double salary;
}
