package be.skenteridis.courses.dto;

import jakarta.validation.constraints.NotBlank;

public class CourseRequestDTO {
    @NotBlank(message = "Course name can't be blank!")
    private String name;

    @NotBlank(message = "Course description can't be blank!")
    private String description;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
