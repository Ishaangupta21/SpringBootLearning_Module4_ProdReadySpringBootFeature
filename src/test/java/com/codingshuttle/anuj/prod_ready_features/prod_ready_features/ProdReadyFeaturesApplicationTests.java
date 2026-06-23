package com.codingshuttle.anuj.prod_ready_features.prod_ready_features;

import com.codingshuttle.anuj.prod_ready_features.prod_ready_features.client.EmployeeClient;
import com.codingshuttle.anuj.prod_ready_features.prod_ready_features.client.impl.EmployeeClientImpl;
import com.codingshuttle.anuj.prod_ready_features.prod_ready_features.dto.EmployeeDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
class ProdReadyFeaturesApplicationTests {

	@Autowired
	private EmployeeClient employeeClient;

	@Test
	public void getAllEmployees(){
		List<EmployeeDTO> employeeDTOList = employeeClient.getAllEmployee();
		System.out.println(employeeDTOList);
	}

	@Test
	public void getEmployeeById(){
		EmployeeDTO employeeDTO = employeeClient.getEmployeeById(1L);
		System.out.println(employeeDTO);
	}

	@Test
	public void createNewEmployee(){
		EmployeeDTO employeeDTO = new EmployeeDTO(
				null,
				"Ishaan",
				"ishaan@gmail.com",
				22,
				LocalDate.of(2026,1,5),
				"USER",
				50000.0,
				true
		);

		EmployeeDTO savedEmployeeDTO = employeeClient.createNewEmployee(employeeDTO);
		System.out.println(savedEmployeeDTO);
	}

}
