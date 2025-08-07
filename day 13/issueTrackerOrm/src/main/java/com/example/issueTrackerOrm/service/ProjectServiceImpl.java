package com.example.issueTrackerOrm.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.issueTrackerOrm.domain.Project;
import com.example.issueTrackerOrm.dto.ProjectRequestDto;
import com.example.issueTrackerOrm.dto.ProjectResponseDto;
import com.example.issueTrackerOrm.exception.DuplicateResourceException;
import com.example.issueTrackerOrm.exception.InvalidRequestException;
import com.example.issueTrackerOrm.exception.ResourceNotFoundException;
import com.example.issueTrackerOrm.mapper.ProjectMapper;
import com.example.issueTrackerOrm.repository.ProjectRepository;

import jakarta.validation.Valid;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projrepo;

    @Override
    public List<ProjectResponseDto> getallproject() {
        List <Project> projects= projrepo.findAll();
        if(projects.isEmpty()){
            throw new ResourceNotFoundException("No projects found");
        }
        return projects.stream()
           .map(ProjectMapper:: toProjectResponseDto)
           .collect(Collectors.toList());
                 
    }

    @Override
    public ProjectResponseDto createProject(ProjectRequestDto projectrequest) {
        Project existingProject = projrepo.findByName(projectrequest.getName());
        if(existingProject != null){
            throw new DuplicateResourceException("Project with name '" + projectrequest.getName() + "' already exists");
        }
        Project project=ProjectMapper.toProjectEntity(projectrequest);
        Project saved=projrepo.save(project);
        return ProjectMapper.toProjectResponseDto(saved);
    }

    @Override
    public ProjectResponseDto findByName(String name) {
        if(name == null || name.trim().isEmpty()){
            throw new InvalidRequestException("Project name cannot be null or empty");
        }
        Project project=projrepo.findByName(name);
        if (project == null) {
            throw new ResourceNotFoundException("Project with name " + name + " not found");
        }
        return ProjectMapper.toProjectResponseDto(project);
    }

    @Override
    public ProjectResponseDto findByProjectId(long projectId) {
        if(projectId <= 0){
            throw new InvalidRequestException("Project ID must be a positive number");
        }
        Project project=projrepo.findById(projectId)
            .orElseThrow(() -> new ResourceNotFoundException("Project with ID " + projectId + " not found"));
        return ProjectMapper.toProjectResponseDto(project);
    }

    @Override
    public void deleteByProjectId(long projectId) {
        if(projectId <= 0){
            throw new InvalidRequestException("Project ID must be a positive number");
        }
        Project project = projrepo.findById(projectId).orElse(null);
        if(project == null){
            throw new ResourceNotFoundException("Project with ID " + projectId + " not found");
        }
        projrepo.deleteById(projectId);
    }
    @Override
    public int getBugCount(long projectId) {
        if(projectId <= 0){
            throw new InvalidRequestException("Project ID must be a positive number");
        }
        Project project = projrepo.findById(projectId).orElse(null);
        if(project == null){
            throw new ResourceNotFoundException("Project with ID " + projectId + " not found");
        }
        return projrepo.countBugsByProjectId(projectId);
    }
    @Override
    public List<String> listAllProjectNames() {
        List<String> names = projrepo.getAllProjectNames();
        if(names.isEmpty()){
            throw new ResourceNotFoundException("No projects found");
        }
        return names;
    }
    @Override
    public ProjectResponseDto updateProject(Long id,ProjectRequestDto projectrequest) {
        if(id == null || id <= 0){
            throw new InvalidRequestException("Project ID must be a positive number");
        }
        Project existingProject = projrepo.findById(id).orElse(null);
        if (existingProject == null) {
            throw new ResourceNotFoundException("Project with ID " + id + " not found");
        }
    
        if(!existingProject.getName().equals(projectrequest.getName())){
            Project duplicateProject = projrepo.findByName(projectrequest.getName());
            if(duplicateProject != null){
                throw new DuplicateResourceException("Project with name '" + projectrequest.getName() + "' already exists");
            }
        }
        
        existingProject.setName(projectrequest.getName());
        Project updated = projrepo.save(existingProject);
        return ProjectMapper.toProjectResponseDto(updated);
    }

}
