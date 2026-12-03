package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final Map<Long, Project> projectStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public List<Project> getAllProjects() {
        return new ArrayList<>(projectStore.values());
    }

    @Override
    public List<Project> getAllProjectsForDeveloper(Long developerId) {
        List<Project> developerProjects = new ArrayList<>();
        for (Project project : projectStore.values()) {
            if (developerId.equals(project.getDeveloperId())) {
                developerProjects.add(project);
            }
        }
        return developerProjects;
    }

    @Override
    public Project createProject(Project project) {
        project.setId(idCounter.getAndIncrement());
        projectStore.put(project.getId(), project);
        return project;
    }

    @Override
    public Project updateProject(Long projectId, Project project) {
        Project existingProject = projectStore.get(projectId);
        if (existingProject == null) {
            return null;
        }

        project.setId(projectId);
        project.setCreatedAt(existingProject.getCreatedAt());
        projectStore.put(projectId, project);
        return project;
    }

    @Override
    public boolean deleteProject(Long projectId) {
        return projectStore.remove(projectId) != null;
    }
}
