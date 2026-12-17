package com.devconnect.DevConnect.dto.developer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSetter;

import java.util.HashSet;
import java.util.Set;

public class PatchDeveloperRequestDTO {
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private String githubUrl;
    private String linkedInUrl;
    private Double yearsOfExperience;

    @JsonIgnore
    private final Set<String> providedFields = new HashSet<>();

    @JsonSetter("name") public void setName(String name) { this.name = name; providedFields.add("name"); }
    @JsonSetter("email") public void setEmail(String email) { this.email = email; providedFields.add("email"); }
    @JsonSetter("phoneNumber") public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; providedFields.add("phoneNumber"); }
    @JsonSetter("bio") public void setBio(String bio) { this.bio = bio; providedFields.add("bio"); }
    @JsonSetter("githubUrl") public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; providedFields.add("githubUrl"); }
    @JsonSetter("linkedInUrl") public void setLinkedInUrl(String linkedInUrl) { this.linkedInUrl = linkedInUrl; providedFields.add("linkedInUrl"); }
    @JsonSetter("yearsOfExperience") public void setYearsOfExperience(Double yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; providedFields.add("yearsOfExperience"); }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getBio() { return bio; }
    public String getGithubUrl() { return githubUrl; }
    public String getLinkedInUrl() { return linkedInUrl; }
    public Double getYearsOfExperience() { return yearsOfExperience; }
    public boolean has(String field) { return providedFields.contains(field); }
}
