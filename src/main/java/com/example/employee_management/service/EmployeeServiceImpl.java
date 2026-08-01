package com.example.employee_management.service;


import com.example.employee_management.dto.EmployeeDTO;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;



@Service
public class EmployeeServiceImpl implements EmployeeService {


    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeServiceImpl.class);



    @Autowired
    private EmployeeRepository repository;



    // CREATE EMPLOYEE
    @Override
    public EmployeeDTO createEmployee(EmployeeDTO dto) {


        logger.info("Creating employee with email: {}", dto.getEmail());


        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());



        Employee savedEmployee = repository.save(employee);



        logger.info("Employee created successfully with id: {}",
                savedEmployee.getId());



        return convertToDTO(savedEmployee);
    }





    // GET ALL EMPLOYEES
    @Override
    public List<EmployeeDTO> getAllEmployees() {


        logger.info("Fetching all employees");


        List<EmployeeDTO> employees =
                repository.findAll()
                        .stream()
                        .map(this::convertToDTO)
                        .collect(Collectors.toList());



        logger.info("Total employees found: {}",
                employees.size());



        return employees;
    }






    // GET EMPLOYEE BY ID
    @Override
    public EmployeeDTO getEmployeeById(Long id) {


        logger.info("Fetching employee with id: {}", id);



        Employee employee = repository.findById(id)
                .orElseThrow(() -> {


                    logger.error(
                            "Employee not found with id: {}",
                            id
                    );


                    return new RuntimeException(
                            "Employee not found with id: " + id
                    );

                });



        return convertToDTO(employee);
    }






    // UPDATE EMPLOYEE
    @Override
    public EmployeeDTO updateEmployee(Long id,
                                      EmployeeDTO dto) {



        logger.info("Updating employee with id: {}", id);



        Employee employee = repository.findById(id)
                .orElseThrow(() -> {


                    logger.error(
                            "Employee not found with id: {}",
                            id
                    );


                    return new RuntimeException(
                            "Employee not found with id: " + id
                    );

                });



        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());



        Employee updatedEmployee =
                repository.save(employee);



        logger.info(
                "Employee updated successfully with id: {}",
                id
        );



        return convertToDTO(updatedEmployee);
    }






    // DELETE EMPLOYEE
    @Override
    public void deleteEmployee(Long id) {


        logger.info("Deleting employee with id: {}", id);



        Employee employee = repository.findById(id)
                .orElseThrow(() -> {


                    logger.error(
                            "Employee not found with id: {}",
                            id
                    );


                    return new RuntimeException(
                            "Employee not found with id: " + id
                    );

                });



        repository.delete(employee);



        logger.info(
                "Employee deleted successfully with id: {}",
                id
        );

    }







    // ENTITY TO DTO CONVERSION
    private EmployeeDTO convertToDTO(Employee employee) {


        return new EmployeeDTO(

                employee.getId(),

                employee.getName(),

                employee.getEmail(),

                employee.getDepartment(),

                employee.getSalary()

        );

    }

}