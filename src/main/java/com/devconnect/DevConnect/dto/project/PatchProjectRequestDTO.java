package com.devconnect.DevConnect.dto.project;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSetter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PatchProjectRequestDTO {
    private String title;
    private String description;
    private Long ownerId;
    private String githubUrl;
    private List<Long> techStackIds;
    @JsonIgnore private final Set<String> providedFields = new HashSet<>();

    @JsonSetter("title") public void setTitle(String title) { this.title=title; providedFields.add("title"); }
    @JsonSetter("description") public void setDescription(String description) { this.description=description; providedFields.add("description"); }
    @JsonSetter("ownerId") public void setOwnerId(Long ownerId) { this.ownerId=ownerId; providedFields.add("ownerId"); }
    @JsonSetter("githubUrl") public void setGithubUrl(String githubUrl) { this.githubUrl=githubUrl; providedFields.add("githubUrl"); }
    @JsonSetter("techStackIds") public void setTechStackIds(List<Long> techStackIds) { this.techStackIds=techStackIds; providedFields.add("techStackIds"); }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Long getOwnerId() { return ownerId; }
    public String getGithubUrl() { return githubUrl; }
    public List<Long> getTechStackIds() { return techStackIds; }
    public boolean has(String field) { return providedFields.contains(field); }
}
