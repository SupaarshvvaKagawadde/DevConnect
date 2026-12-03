package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.model.Project;

import java.util.List;

public interface ProjectService {

    List<Project> getAllProjects();

    List<Project> getAllProjectsForDeveloper(Long developerId);

    Project createProject(Project project);

    Project updateProject(Long projectId, Project project);

    boolean deleteProject(Long projectId);
}
