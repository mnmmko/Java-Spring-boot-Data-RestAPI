package com.example.spring.data.controller;

import com.example.spring.data.model.dto.EmpoyeeDto.EmployeeDto;
import com.example.spring.data.model.dto.EmpoyeeDto.EmployeeDtoUpdate;
import com.example.spring.data.model.dto.UserDto.UserEmpResponseDto;
import com.example.spring.data.model.entity.Employee.Employee;
import com.example.spring.data.sevices.EmpServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private  EmpServices empServices;


    @GetMapping("/get-emp")
    public Employee getemps(@Valid @RequestParam Integer id) {
        return empServices.getemp(id);
    }

    @GetMapping("/get-emps")
    public UserEmpResponseDto getemp(@Valid @RequestParam Integer id) {
        return empServices.getempuser(id);
    }

    @GetMapping("/get-allemp")
    public List<EmployeeDto> getallemp(@Valid @RequestParam(required = false) Integer id,@RequestParam(required = false) String firstname, @RequestParam(required = false)String lastname) {
        return empServices.getalluser(id,firstname,lastname);
    }

    @PostMapping("/add-emp")
    public EmployeeDto addEmployee(@Valid @RequestBody Employee employee) {
    return empServices.saveEmployee(employee);
    }

    @DeleteMapping("/delete-emp")
    public ResponseEntity<Map<String, String>> deleteEmployee(@RequestParam Integer id) {
        empServices.deleteEmployee(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "تم حذف المستخدم بنجاح");

        return ResponseEntity.ok(response);
    }

    @PutMapping("/edit-emp")
    public EmployeeDto editEmployee(@RequestBody @Valid Employee employee) {
        return empServices.updateEmployee(employee);
    }

    @PatchMapping("/update-emp/{empId}")
    public EmployeeDto editpartEmployee(@PathVariable("empId") Integer id, @Valid @RequestBody EmployeeDtoUpdate dto) {
        Employee emp=empServices.getemp(id);
        if(dto.getFirstname()!=null) {
            emp.setFirstname(dto.getFirstname());
        }if(dto.getLastname()!=null) {
            emp.setLastname(dto.getLastname());
        }if(dto.getSalary()!=null) {
            emp.setSalary(dto.getSalary());
        }
        return empServices.updateEmployee(emp);
    }
}
