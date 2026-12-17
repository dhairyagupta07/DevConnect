package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.Project;

import java.time.LocalDateTime;
import java.util.List;

public class ProjectResponseDTO {
    private Long id;
    private String title;
    private String description;
    private Long ownerId;
    private String ownerName;
    private String githubUrl;
    private List<String> techStack;
    private LocalDateTime createdAt;

    public static ProjectResponseDTO from(Project p) {
        ProjectResponseDTO r = new ProjectResponseDTO();
        r.id=p.getProjectId(); r.title=p.getProjectTitle(); r.description=p.getDescription();
        r.githubUrl=p.getGithubUrl(); r.createdAt=p.getCreatedAt();
        if (p.getOwner()!=null) { r.ownerId=p.getOwner().getDeveloperId(); r.ownerName=p.getOwner().getName(); }
        r.techStack=p.getTechStack()==null ? List.of() : p.getTechStack().stream().map(s -> s.getName()).sorted().toList();
        return r;
    }

    public Long getId() { return id; } public void setId(Long id) { this.id=id; }
    public String getTitle() { return title; } public void setTitle(String title) { this.title=title; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description=description; }
    public Long getOwnerId() { return ownerId; } public void setOwnerId(Long ownerId) { this.ownerId=ownerId; }
    public String getOwnerName() { return ownerName; } public void setOwnerName(String ownerName) { this.ownerName=ownerName; }
    public String getGithubUrl() { return githubUrl; } public void setGithubUrl(String githubUrl) { this.githubUrl=githubUrl; }
    public List<String> getTechStack() { return techStack; } public void setTechStack(List<String> techStack) { this.techStack=techStack; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime createdAt) { this.createdAt=createdAt; }
}
