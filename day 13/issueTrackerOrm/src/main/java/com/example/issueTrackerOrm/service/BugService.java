package com.example.issueTrackerOrm.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import com.example.issueTrackerOrm.domain.Bug;
import com.example.issueTrackerOrm.domain.Project;
import com.example.issueTrackerOrm.dto.BugRequestDto;
import com.example.issueTrackerOrm.dto.BugResponseDto;
import com.example.issueTrackerOrm.exception.BugStateException;
import com.example.issueTrackerOrm.exception.InvalidRequestException;
import com.example.issueTrackerOrm.exception.ResourceNotFoundException;
import com.example.issueTrackerOrm.mapper.BugMapper;
import com.example.issueTrackerOrm.repository.BugRepository;
import com.example.issueTrackerOrm.repository.ProjectRepository;

@Service
public class BugService {

    @Autowired
    private BugRepository bugRepository;
    
    @Autowired
    private ProjectRepository projectRepository;

    public List<BugResponseDto> getAllBugs(){
        List<Bug> bugs = bugRepository.findAll();
        if(bugs.isEmpty()) {
            throw new ResourceNotFoundException("No bugs found");
        }
        return bugs.stream()
                .map(BugMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<BugResponseDto> findByStatus(String status){
        if(status == null || status.trim().isEmpty()){
            throw new InvalidRequestException("Status cannot be null or empty");
        }
        List<Bug> bugs = bugRepository.findByStatus(status);
        if(bugs.isEmpty()){
            throw new ResourceNotFoundException("No bugs found with status: " + status);
        }
        return bugs.stream()
                .map(BugMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<BugResponseDto> findByProjectId(long  project_id){
        if(project_id <= 0){
            throw new InvalidRequestException("Project ID must be a positive number");
        }
        List<Bug> bugs = bugRepository.findByProjectId(project_id);
        if(bugs.isEmpty()){
            throw new ResourceNotFoundException("No bugs found for project ID: " + project_id);
        }
        return bugs.stream()
                .map(BugMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<BugResponseDto> findByAssignedToId(int userid){
        if(userid <= 0){
            throw new InvalidRequestException("User ID must be a positive number");
        }
        List<Bug> bugs = bugRepository.findByAssignedToId(userid);
        if(bugs.isEmpty()){
            throw new ResourceNotFoundException("No bugs found assigned to user ID: " + userid);
        }
        return bugs.stream()
                .map(BugMapper::toResponseDto)
                .collect(Collectors.toList());
    }
     public List<BugResponseDto> findUnresolvedBugsByUserId(@Param("userid") Long userid){
        if(userid == null || userid <= 0){
            throw new InvalidRequestException("User ID must be a positive number");
        }
        List<Bug> bugs = bugRepository.findUnresolvedBugsByUserId(userid);
        if(bugs.isEmpty()){
            throw new ResourceNotFoundException("No unresolved bugs found for user ID: " + userid);
        }
        return bugs.stream()
                .map(BugMapper::toResponseDto)
                .collect(Collectors.toList());
     }
     public Long countBugsByProjectId(Long projectId){
        if(projectId == null || projectId <= 0){
            throw new InvalidRequestException("Project ID must be a positive number");
        }
        return bugRepository.countBugsByProjectId(projectId);
     }

    public BugResponseDto findById(long id){
        if(id <= 0){
            throw new InvalidRequestException("Bug ID must be a positive number");
        }
        Bug bug = bugRepository.findById(id);
        if(bug == null) {
            throw new ResourceNotFoundException("Bug not found with id: " + id);
        }
        return BugMapper.toResponseDto(bug);
    }
    
    public BugResponseDto save(BugRequestDto bugRequestDto){
        Project project = projectRepository.findById(bugRequestDto.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + bugRequestDto.getProjectId()));
        
        Bug bug = BugMapper.toEntity(bugRequestDto, project);
        Bug savedBug = bugRepository.save(bug);
        return BugMapper.toResponseDto(savedBug);
    }
    public void deleteById(long id){
        if(id <= 0){
            throw new InvalidRequestException("Bug ID must be a positive number");
        }
        Bug existingBug = bugRepository.findById(id);
        if(existingBug == null) {
            throw new ResourceNotFoundException("Bug not found with id: " + id);
        }
        bugRepository.deleteById(id);
    }
    public BugResponseDto updateBug(long id, BugRequestDto bugRequestDto){
        if(id <= 0){
            throw new InvalidRequestException("Bug ID must be a positive number");
        }
        Bug existingBug = bugRepository.findById(id);
        if(existingBug == null){
            throw new ResourceNotFoundException("Bug not found with id: " + id);
        }
        
        Project project = projectRepository.findById(bugRequestDto.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + bugRequestDto.getProjectId()));
        
        String currentStatus = existingBug.getStatus();
        String newStatus = bugRequestDto.getStatus();
        
        if("CLOSED".equals(currentStatus) && !"CLOSED".equals(newStatus)) {
            throw new BugStateException("Cannot change status from CLOSED to " + newStatus);
        }
        
        if("OPEN".equals(currentStatus) && "CLOSED".equals(newStatus)) {
            throw new BugStateException("Cannot change status directly from OPEN to CLOSED. Must go through RESOLVED first");
        }
        
        existingBug.setTitle(bugRequestDto.getTitle());
        existingBug.setDescription(bugRequestDto.getDescription());
        existingBug.setStatus(bugRequestDto.getStatus());
        existingBug.setPriority(bugRequestDto.getPriority());
        existingBug.setProject(project);
        
        Bug updatedBug = bugRepository.save(existingBug);
        return BugMapper.toResponseDto(updatedBug);
    }
}
