package estudando.api.services.impl;

import estudando.api.model.Employee;
import estudando.api.repository.employeeRepository;
import estudando.api.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

//implementação das funções
@Service
public class employeeServiceIMPL implements EmployeeService {

    @Autowired
    private employeeRepository employeeRepository;
    
    //save employee in database
    @Override
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override 
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    //get employee using id 
    @Override
    public Employee getEmployeeById(long id) {
        Optional<Employee> employee = employeeRepository.findById(id); //get value by url id
        if(employee.isPresent()){
            return employee.get();
        }else {
            throw new RuntimeException();
        }
    }

    @Override
    public Employee updateEmployee(Employee employee, long id) {
        Employee existingEmployee = employeeRepository.findById(id).orElseThrow(
            () -> new RuntimeException()
        );

        existingEmployee.setFirstName(employee.getFirstName());
        existingEmployee.setLastName(employee.getLastName());
        existingEmployee.setEmail(employee.getEmail());
        employeeRepository.save(existingEmployee);
        return existingEmployee;
    }

    @Override
    public void deleteEmployee(long id) {
        employeeRepository.findById(id).orElseThrow(() -> new RuntimeException());
        employeeRepository.deleteById(id);
    }

}
