package com.example.spring.data.controller;

import com.example.spring.data.model.dto.EmployeeDto;
import com.example.spring.data.model.entity.Employee;
import com.example.spring.data.sevices.EmpServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private  EmpServices empServices;


    @GetMapping("/get-emp")
    public EmployeeDto getuser(@RequestParam Integer id) {
        return empServices.getuser(id);
    }

    @GetMapping("/get-allemp")
    public List<EmployeeDto> getalluser(@RequestParam(required = false) Integer id,@RequestParam(required = false) String firstname, @RequestParam(required = false)String lastname) {
        return empServices.getalluser(id,firstname,lastname);
    }

    @PostMapping("/add-emp")
    public EmployeeDto addEmployee(@RequestBody Employee employee) {
    return empServices.saveEmployee(employee);
    }

    @DeleteMapping("/delete-emp")
    public void deleteEmployee(@RequestParam Integer id) {
        empServices.deleteEmployee(id);
    }

    @PutMapping("/edit-emp")
    public EmployeeDto editEmployee(@RequestBody Employee employee) {
        return empServices.updateEmployee(employee);
    }
}
