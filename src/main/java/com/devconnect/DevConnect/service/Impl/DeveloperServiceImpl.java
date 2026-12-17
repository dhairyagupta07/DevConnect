package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll().stream().map(DeveloperResponseDTO::from).toList();
    }

    @Override
    public DeveloperResponseDTO getDeveloperById(Long developerId) {
        Developer developer = developerRepository.findById(developerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Developer", "id", developerId
                ));

        return DeveloperResponseDTO.from(developer);
    }

    @Override
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.getDeveloperBySkill(skill).stream().map(DeveloperResponseDTO::from).toList();
    }

    @Override
    public DeveloperResponseDTO createDeveloper(
            CreateDeveloperRequestDTO createDeveloperRequestDTO
    ) {

        if(developerRepository.existsByEmailOrPhoneNumber(
                createDeveloperRequestDTO.getEmail(), createDeveloperRequestDTO.getPhoneNumber())) {
            return null;
        }

        Developer newDeveloper = new Developer();
        newDeveloper.setName(createDeveloperRequestDTO.getName());
        newDeveloper.setEmail(createDeveloperRequestDTO.getEmail());
        newDeveloper.setPhoneNumber(createDeveloperRequestDTO.getPhoneNumber());
        newDeveloper.setBio(createDeveloperRequestDTO.getBio());
        newDeveloper.setLinkedInURL(createDeveloperRequestDTO.getLinkedInUrl());
        newDeveloper.setGitHubURL(createDeveloperRequestDTO.getGithubUrl());
        newDeveloper.setYearsOfExperience(createDeveloperRequestDTO.getYearsOfExperience());
        if (createDeveloperRequestDTO.getSkillIds() != null) {
            List<Skill> skills = new java.util.ArrayList<>(skillRepository.findAllById(createDeveloperRequestDTO.getSkillIds()));
            if (skills.size() != createDeveloperRequestDTO.getSkillIds().stream().distinct().count()) {
                throw new IllegalArgumentException("One or more skillIds do not exist");
            }
            newDeveloper.setSkills(skills);
        }

        Developer savedDeveloper = developerRepository.save(newDeveloper);

        return DeveloperResponseDTO.from(savedDeveloper);
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long id, UpdateDeveloperRequestDTO request) {
        Developer developer = find(id);
        ensureUnique(request.getEmail(), request.getPhoneNumber(), id);
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setGitHubURL(request.getGithubUrl());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

    @Override
    public DeveloperResponseDTO patchDeveloper(Long id, PatchDeveloperRequestDTO request) {
        Developer developer = find(id);
        requireIfProvided(request, "name");
        requireIfProvided(request, "email");
        requireIfProvided(request, "phoneNumber");
        requireIfProvided(request, "bio");
        requireIfProvided(request, "yearsOfExperience");
        if (request.has("name")) developer.setName(request.getName());
        if (request.has("email")) developer.setEmail(request.getEmail());
        if (request.has("phoneNumber")) developer.setPhoneNumber(request.getPhoneNumber());
        if (request.has("bio")) developer.setBio(request.getBio());
        if (request.has("githubUrl")) developer.setGitHubURL(request.getGithubUrl());
        if (request.has("linkedInUrl")) developer.setLinkedInURL(request.getLinkedInUrl());
        if (request.has("yearsOfExperience")) developer.setYearsOfExperience(request.getYearsOfExperience());
        ensureUnique(developer.getEmail(), developer.getPhoneNumber(), id);
        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

    private Developer find(Long id) {
        return developerRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Developer", "id", id));
    }

    private void requireIfProvided(PatchDeveloperRequestDTO request, String field) {
        if (request.has(field) && getPatchValue(request, field) == null) {
            throw new IllegalArgumentException(field + " cannot be null");
        }
    }

    private Object getPatchValue(PatchDeveloperRequestDTO request, String field) {
        return switch (field) {
            case "name" -> request.getName();
            case "email" -> request.getEmail();
            case "phoneNumber" -> request.getPhoneNumber();
            case "bio" -> request.getBio();
            case "yearsOfExperience" -> request.getYearsOfExperience();
            default -> null;
        };
    }

    private void ensureUnique(String email, String phoneNumber, Long id) {
        developerRepository.findByEmail(email).filter(d -> !d.getDeveloperId().equals(id)).ifPresent(d -> {
            throw new IllegalStateException("Email is already in use");
        });
        developerRepository.findByPhoneNumber(phoneNumber).filter(d -> !d.getDeveloperId().equals(id)).ifPresent(d -> {
            throw new IllegalStateException("Phone number is already in use");
        });
    }

}
