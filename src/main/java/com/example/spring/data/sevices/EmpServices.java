package com.example.spring.data.sevices;

import com.example.spring.data.model.dto.EmpoyeeDto.EmployeeDto;
import com.example.spring.data.model.dto.UserDto.RegisterDto;
import com.example.spring.data.model.dto.UserDto.UserDto;
import com.example.spring.data.model.dto.UserDto.UserEmpResponseDto;
import com.example.spring.data.model.entity.Employee.Employee;
import com.example.spring.data.model.entity.User.User;
import com.example.spring.data.repository.EmpRepo;
import com.example.spring.data.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class EmpServices {

    private final   EmpRepo empRepo;

    private final   UserRepo userRepo;

    public EmpServices(EmpRepo empRepo, UserRepo userRepo) {
        this.empRepo = empRepo;
        this.userRepo = userRepo;
    }



    public Employee getemp(Integer id) {
        Optional<Employee> emp = this.empRepo.findById(id);
        if (emp.isPresent()) {
            return emp.get();
        } else {
            return null;
        }
    }


    public UserEmpResponseDto getempuser(Integer id){
        Employee emp = this.empRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found"));

          String username = SecurityContextHolder.getContext().getAuthentication().getName();

            User user = this.userRepo.findByUsername(username)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Logged user not found"));

            UserDto userDto = new UserDto();
            userDto.setId(user.getId());
            userDto.setUsername(user.getUsername());
            userDto.setFirstname(user.getFirstname());
            userDto.setLastname(user.getLastname());

            // map employee → dto
            EmployeeDto empDto = new EmployeeDto();
            empDto.setId(emp.getId());
            empDto.setFirstname(emp.getFirstname());
            empDto.setLastname(emp.getLastname());
            empDto.setSalary(emp.getSalary());


            // wrap response
            UserEmpResponseDto response = new UserEmpResponseDto();
            response.setUser(userDto);
            response.setEmp(empDto);

        return response;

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
