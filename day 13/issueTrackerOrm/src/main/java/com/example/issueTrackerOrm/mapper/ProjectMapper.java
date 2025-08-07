package com.example.issueTrackerOrm.mapper;

import com.example.issueTrackerOrm.domain.Project;
import com.example.issueTrackerOrm.dto.ProjectRequestDto;
import com.example.issueTrackerOrm.dto.ProjectResponseDto;

public class ProjectMapper {
    
    public static Project toProjectEntity(ProjectRequestDto projectrequest){
        if(projectrequest==null){
            return null;
        }
        Project project = new Project();
        project.setName(projectrequest.getName());
        return project;
    }
    public static ProjectResponseDto toProjectResponseDto(Project project){
        if(project==null){
            return null;
        }
        ProjectResponseDto projectresponse= new ProjectResponseDto();
        projectresponse.setId(project.getId());
        projectresponse.setName(project.getName());
        return projectresponse;
    }
}
