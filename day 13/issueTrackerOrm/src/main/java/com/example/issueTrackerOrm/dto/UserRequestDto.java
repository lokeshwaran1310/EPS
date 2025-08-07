package com.example.issueTrackerOrm.dto;

import jakarta.validation.constraints.NotBlank;

public class UserRequestDto {
    @NotBlank(message="Name should not be empty")
    private String name;

   @NotBlank(message="Role should not be empty")
    private String role;

   public String getName() {
    return name;
   }

   public void setName(String name) {
    this.name = name;
   }

   public String getRole() {
    return role;
   }

   public void setRole(String role) {
    this.role = role;
   }



}
