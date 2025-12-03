package com.example.spring.data.model.dto.UserDto;

import com.example.spring.data.model.dto.EmpoyeeDto.EmployeeDto;

public class UserEmpResponseDto {
    private UserDto user;
    private EmployeeDto emp;

    public void setUser(UserDto user) {
        this.user = user;
    }

    public void setEmp(EmployeeDto emp) {
        this.emp = emp;
    }
}
