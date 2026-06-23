package com.codingshuttle.anuj.prod_ready_features.prod_ready_features.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class EmployeeDTO {
   private Long id;

   private String name;

   private String email;

   private Integer age;

   private LocalDate dateOfJoining;

   private String role; //Admin Or User

   private Double salary;

   private Boolean isActive;
}
