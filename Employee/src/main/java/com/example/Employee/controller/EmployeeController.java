package com.example.Employee.controller;

import com.example.Employee.Service.EmployeeService;
import com.example.Employee.entity.Employee;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/post")
    public Employee postEmployee(@RequestBody Employee employee){
            return employeeService.postEmployee(employee);
    }

    @GetMapping("/employee")
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployee();
    }
    @DeleteMapping("/employee/{id}")
    public ResponseEntity<?> deleteEmp(@PathVariable Long id){
        try{
            employeeService.deleteEmp(id);
            return new ResponseEntity<>("Deleted success", HttpStatus.OK);
        }
        catch(EntityNotFoundException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id){
        Employee emp = employeeService.getEmployeeId(id);
        if(emp==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(emp);
    }

    @PatchMapping("/employee/{id}")
    public ResponseEntity<?> updateEmp(@PathVariable Long id, @RequestBody Employee emp){
        Employee updatedEmp = employeeService.updateEmployee(id,emp);

        if(updatedEmp == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        return ResponseEntity.ok(updatedEmp);
    }

}
