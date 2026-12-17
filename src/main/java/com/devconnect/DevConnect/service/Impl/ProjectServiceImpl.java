package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream().map(ProjectResponseDTO::from).toList();
    }

    @Override public ProjectResponseDTO getProjectById(Long id) {
        return ProjectResponseDTO.from(projectRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Project", "id", id)));
    }

    @Override public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return projectRepository.findBySkillName(skill).stream().map(ProjectResponseDTO::from).toList();
    }

    @Override public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id) {
        if (!developerRepository.existsById(id)) throw new ResourceNotFoundException("Developer", "id", id);
        return projectRepository.findByDeveloperId(id).stream().map(ProjectResponseDTO::from).toList();
    }

    @Override public ProjectResponseDTO createProject(CreateProjectRequestDTO request) {
        Project project = new Project();
        project.setProjectTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setOwner(developerRepository.findById(request.getOwnerId()).orElseThrow(() ->
                new ResourceNotFoundException("Developer", "id", request.getOwnerId())));
        project.setGithubUrl(request.getGithubUrl());
        project.setTechStack(resolveSkills(request.getTechStackIds()));
        return ProjectResponseDTO.from(projectRepository.save(project));
    }

    @Override public ProjectResponseDTO replaceProject(Long id, UpdateProjectRequestDTO request) {
        Project project=find(id);
        project.setProjectTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setOwner(developerRepository.findById(request.getOwnerId()).orElseThrow(() ->
                new ResourceNotFoundException("Developer", "id", request.getOwnerId())));
        project.setGithubUrl(request.getGithubUrl());
        project.setTechStack(resolveSkills(request.getTechStackIds()));
        return ProjectResponseDTO.from(projectRepository.save(project));
    }

    @Override public ProjectResponseDTO updateProject(Long id, PatchProjectRequestDTO request) {
        Project project=find(id);
        if (request.has("title") && request.getTitle()==null) throw new IllegalArgumentException("title cannot be null");
        if (request.has("description") && request.getDescription()==null) throw new IllegalArgumentException("description cannot be null");
        if (request.has("ownerId") && request.getOwnerId()==null) throw new IllegalArgumentException("ownerId cannot be null");
        if (request.has("title")) project.setProjectTitle(request.getTitle());
        if (request.has("description")) project.setDescription(request.getDescription());
        if (request.has("ownerId")) project.setOwner(developerRepository.findById(request.getOwnerId()).orElseThrow(() ->
                new ResourceNotFoundException("Developer", "id", request.getOwnerId())));
        if (request.has("githubUrl")) project.setGithubUrl(request.getGithubUrl());
        if (request.has("techStackIds")) project.setTechStack(resolveSkills(request.getTechStackIds()));
        return ProjectResponseDTO.from(projectRepository.save(project));
    }

    private Project find(Long id) {
        return projectRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Project","id",id));
    }

    private List<Skill> resolveSkills(List<Long> ids) {
        if (ids==null || ids.isEmpty()) return new ArrayList<>();
        List<Skill> skills=new ArrayList<>(skillRepository.findAllById(ids));
        if (skills.size()!=ids.stream().distinct().count()) throw new IllegalArgumentException("One or more techStackIds do not exist");
        return skills;
    }
}
