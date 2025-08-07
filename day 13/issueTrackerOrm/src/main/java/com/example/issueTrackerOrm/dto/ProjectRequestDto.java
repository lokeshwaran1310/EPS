package com.example.issueTrackerOrm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProjectRequestDto {
    @NotBlank(message = "Project name cannot be blank")
    @Size(max=20,message="Project name cannot exceed 20 characters")
    private String name;
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
