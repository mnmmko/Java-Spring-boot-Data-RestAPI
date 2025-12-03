package com.example.spring.data.model.dto.UserDto;


import com.example.spring.data.model.dto.EmpoyeeDto.EmployeeDto;
import com.example.spring.data.model.entity.Employee.Employee;
import com.example.spring.data.model.entity.User.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private Integer id;
    private String username;
    private String firstname;
    private String lastname;

    public static UserDto toDto(User entity) {
        return UserDto.builder()
                .id(entity.getId())
                .firstname(entity.getFirstname())
                .lastname(entity.getLastname())
                .username(entity.getUsername())
                .build();
    }
}
