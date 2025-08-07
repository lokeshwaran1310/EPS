package com.example.issueTrackerOrm.service;

import java.util.List;

import com.example.issueTrackerOrm.dto.ProjectRequestDto;
import com.example.issueTrackerOrm.dto.ProjectResponseDto;

public interface ProjectService {
    List<ProjectResponseDto> getallproject();
    ProjectResponseDto createProject(ProjectRequestDto projectrequest);
    ProjectResponseDto findByName(String name);
    ProjectResponseDto findByProjectId(long projectId);
    void deleteByProjectId(long projectId);
    int getBugCount(long projectId);
    List<String> listAllProjectNames();
    ProjectResponseDto updateProject(Long id, ProjectRequestDto projectrequest);
    
}
