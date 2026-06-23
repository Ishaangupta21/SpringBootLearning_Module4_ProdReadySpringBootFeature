package com.codingshuttle.anuj.prod_ready_features.prod_ready_features.client.impl;

import com.codingshuttle.anuj.prod_ready_features.prod_ready_features.advice.ApiResponse;
import com.codingshuttle.anuj.prod_ready_features.prod_ready_features.client.EmployeeClient;
import com.codingshuttle.anuj.prod_ready_features.prod_ready_features.dto.EmployeeDTO;
import com.codingshuttle.anuj.prod_ready_features.prod_ready_features.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeClientImpl implements EmployeeClient {

    private final RestClient restClient;

    Logger log = LoggerFactory.getLogger(EmployeeClientImpl.class);

    @Override
    public List<EmployeeDTO> getAllEmployee() {
        log.trace("Trying to retrieve all employees");
        try{
            log.info("Trying to call rest client Method to getAll Employees");
            ApiResponse<List<EmployeeDTO>> employeeDTOList = restClient.get()
                    .uri("/employees")
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,(req,res)->{
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("Could get All Employee.");
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.debug("Successfully retrieved all employees");
            log.trace("Retrieved employee List : {}", employeeDTOList.getData());
            return employeeDTOList.getData();
        } catch (Exception e) {
            log.error("Exception occurred in getAllEmployees", e);
            throw new RuntimeException(e);
        }

    }

    @Override
    public EmployeeDTO getEmployeeById(Long employeeId) {
        log.trace("Trying to retrieve employee by ID: {}",employeeId);
        try{
            log.info("Trying to call rest client Method to get Employee by ID");
            ApiResponse<EmployeeDTO> employeeDTOApiResponse = restClient.get()
                    .uri("/employees/{employeeId}", employeeId)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,(req,res)->{
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("Could not get Employee by ID");
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.debug("Successfully retrieved employee with ID: {}", employeeId);
            log.trace("Retrieved employee : {} with ID: {}", employeeDTOApiResponse.getData(),employeeId);
            return employeeDTOApiResponse.getData();
        } catch (Exception e) {
            log.error("Exception occurred in GetEmployeeByID",e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO) {
        log.trace("Trying to create new Employee");
        try{
            log.info("Trying to call rest client Method to create new employee");
            ApiResponse<EmployeeDTO> employeeDTOApiResponse = restClient.post()
                    .uri("employees")
                    .body(employeeDTO)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,(req,res)->{
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("Could not create Employee.");
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.debug("Successfully created employee");
            log.trace("Created the employee : {}", employeeDTOApiResponse.getData());
            return employeeDTOApiResponse.getData();
        } catch (Exception e) {
            log.error("Exception occurred in CreateNewEmployeeMethod", e);
            throw new RuntimeException(e);
        }
    }
}
