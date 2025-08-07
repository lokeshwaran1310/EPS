package com.example.issueTrackerOrm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.issueTrackerOrm.dto.ProjectRequestDto;
import com.example.issueTrackerOrm.dto.ProjectResponseDto;
import com.example.issueTrackerOrm.service.ProjectServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    @Autowired
    private ProjectServiceImpl projimpl;
    @GetMapping("/all")
    public List<ProjectResponseDto> getallproject(){
        return projimpl.getallproject();
    }
    @PostMapping("/create")
    public ProjectResponseDto createProject(@RequestBody @Valid ProjectRequestDto project){
        return projimpl.createProject(project);
    }

    @GetMapping("/find/name/{name}")
    public ProjectResponseDto findByName(@PathVariable String name){
        return projimpl.findByName(name);
    }
    @GetMapping("/find/id/{projectId}")
    public ProjectResponseDto findByProjectId(@PathVariable long projectId){
        return projimpl.findByProjectId(projectId);
    }
    @DeleteMapping("/delete/{projectId}")
    public ResponseEntity<?> deleteProject(@PathVariable long projectId) {
        projimpl.deleteByProjectId(projectId);
        return ResponseEntity.ok("Deleted project with ID: " + projectId);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ProjectResponseDto> updateProject(@PathVariable Long id, @RequestBody @Valid ProjectRequestDto project) {
        ProjectResponseDto updatedProject = projimpl.updateProject(id, project);
        return ResponseEntity.ok(updatedProject);
    }
    @GetMapping("/bugcount/{projectId}")
    public int getBugCount(@PathVariable long projectId) {
        return projimpl.getBugCount(projectId);
    }
    @GetMapping("/all/names")
    public List<String> listAllProjectNames() {
        return projimpl.listAllProjectNames();
    }
    
}
