package com.example.employee_management.service;


import com.example.employee_management.dto.EmployeeDTO;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;




class EmployeeServiceTest {


    @Mock
    private EmployeeRepository repository;


    @InjectMocks
    private EmployeeServiceImpl service;



    @BeforeEach
    void setup(){

        MockitoAnnotations.openMocks(this);

    }





    @Test
    void testCreateEmployee(){


        EmployeeDTO dto =
                new EmployeeDTO(
                        null,
                        "Tejas",
                        "tejas@gmail.com",
                        "CSE",
                        50000.0
                );



        Employee employee = new Employee();

        employee.setId(1L);
        employee.setName("Tejas");
        employee.setEmail("tejas@gmail.com");
        employee.setDepartment("CSE");
        employee.setSalary(50000.0);



        when(repository.save(any(Employee.class)))
                .thenReturn(employee);



        EmployeeDTO result =
                service.createEmployee(dto);



        assertEquals("Tejas",
                result.getName());


        verify(repository, times(1))
                .save(any(Employee.class));

    }





    @Test
    void testGetEmployeeById(){


        Employee employee = new Employee();

        employee.setId(1L);
        employee.setName("Rahul");
        employee.setEmail("rahul@gmail.com");
        employee.setDepartment("IT");
        employee.setSalary(60000.0);



        when(repository.findById(1L))
                .thenReturn(Optional.of(employee));



        EmployeeDTO result =
                service.getEmployeeById(1L);



        assertEquals("Rahul",
                result.getName());

    }





    @Test
    void testDeleteEmployee(){


        Employee employee = new Employee();

        employee.setId(1L);



        when(repository.findById(1L))
                .thenReturn(Optional.of(employee));



        service.deleteEmployee(1L);



        verify(repository)
                .delete(employee);

    }



}
