package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.model.Project;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProjectServiceImplTest {

    private final ProjectServiceImpl projectService = new ProjectServiceImpl();

    @Test
    void createProjectAssignsAnId() {
        Project project = projectService.createProject(
                new Project("DevConnect", "Developer community", List.of("Java"), 1L)
        );

        assertEquals(1L, project.getId());
        assertEquals(project, projectService.getAllProjects().get(0));
    }

    @Test
    void getAllProjectsForDeveloperReturnsOnlyMatchingProjects() {
        Project matchingProject = projectService.createProject(
                new Project("DevConnect", "Developer community", List.of("Java"), 1L)
        );
        projectService.createProject(
                new Project("Portfolio", "Personal site", List.of("HTML"), 2L)
        );

        assertEquals(List.of(matchingProject), projectService.getAllProjectsForDeveloper(1L));
    }

    @Test
    void updateProjectReplacesTheProjectAndPreservesItsId() {
        Project originalProject = projectService.createProject(
                new Project("Old name", "Old description", List.of("Java"), 1L)
        );
        Project replacement = new Project("New name", "New description", List.of("Spring"), 2L);

        Project updatedProject = projectService.updateProject(originalProject.getId(), replacement);

        assertNotNull(updatedProject);
        assertEquals(originalProject.getId(), updatedProject.getId());
        assertEquals("New name", updatedProject.getName());
        assertEquals(originalProject.getCreatedAt(), updatedProject.getCreatedAt());
    }

    @Test
    void deleteProjectReturnsWhetherAProjectWasRemoved() {
        Project project = projectService.createProject(
                new Project("DevConnect", "Developer community", List.of("Java"), 1L)
        );

        assertTrue(projectService.deleteProject(project.getId()));
        assertFalse(projectService.deleteProject(project.getId()));
        assertTrue(projectService.getAllProjects().isEmpty());
    }
}
