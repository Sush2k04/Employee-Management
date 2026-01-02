package com.example.Employee.Service;

import com.example.Employee.entity.Employee;
import com.example.Employee.repository.EmployeeRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final  EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public Employee postEmployee(Employee employee){
        return employeeRepo.save(employee);
    }

    public List<Employee> getAllEmployee(){
        return employeeRepo.findAll();
    }
    public void deleteEmp(Long id){
        if(!employeeRepo.existsById(id)) throw new EntityNotFoundException("Employee with id " + id + "not found");
        employeeRepo.deleteById(id);
    }

    public Employee getEmployeeId(Long id){
        return employeeRepo.findById(id).orElse(null);
    }
    public Employee updateEmployee(Long id,Employee emp){
        Optional<Employee> optionEmp = employeeRepo.findById(id);
        if(optionEmp.isPresent()){
            Employee exisistingEmp = optionEmp.get();

            exisistingEmp.setEmail(emp.getEmail());
            exisistingEmp.setName(emp.getName());
            exisistingEmp.setDepartment(emp.getDepartment());
            exisistingEmp.setPhone(emp.getPhone());

            return employeeRepo.save(exisistingEmp);
        }
        return null;
    }
}
