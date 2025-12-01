package com.example.spring.data.sevices;

import com.example.spring.data.model.dto.EmpoyeeDto.EmployeeDto;
import com.example.spring.data.model.entity.Employee.Employee;
import com.example.spring.data.repository.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class EmpServices {
    @Autowired
    private  EmpRepo empRepo;


    public Employee getuser(Integer id){
        Optional <Employee> emp=this.empRepo.findById(id);
        if(emp.isPresent()){
            return emp.get();
        }else {
            return null;
        }

    }

    public EmployeeDto saveEmployee(Employee employee){
        return EmployeeDto.toDto(this.empRepo.save(employee));

    }

    public void deleteEmployee(Integer id){
         this.empRepo.deleteById(id);
    }

    public EmployeeDto updateEmployee(Employee employee){
        return EmployeeDto.toDto(this.empRepo.save(employee));
    }

    public List<EmployeeDto> getalluser(Integer id,String firstname,String lastname) {

        List<Employee> employees;

        if (id != null) {
            employees = empRepo.findAllById(Collections.singleton(id));
        } else if (firstname != null && lastname != null && id!=null) {
            employees = empRepo.findByFirstnameIgnoreCaseAndLastnameIgnoreCase(firstname,lastname);
        }else if (id != null) {
            employees= empRepo.findAllById(Collections.singleton(id));
        } else if (firstname != null) {
            employees = empRepo.findByFirstnameIgnoreCase(firstname);
        } else if (lastname != null) {
            employees = empRepo.findByLastnameIgnoreCase(lastname);
        } else {
            employees = empRepo.findAll();
        }

        return employees.stream()
                .map(EmployeeDto::toDto)
                .toList();
    }
}
