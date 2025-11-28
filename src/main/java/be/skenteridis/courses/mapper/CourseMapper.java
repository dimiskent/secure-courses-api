package be.skenteridis.courses.mapper;

import be.skenteridis.courses.dto.CourseRequestDTO;
import be.skenteridis.courses.dto.CourseResponseDTO;
import be.skenteridis.courses.model.Course;

public class CourseMapper {
    public Course toCourse(CourseRequestDTO dto) {
        Course course = new Course();
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        return course;
    }

    public CourseResponseDTO toDTO(Course course) {
        CourseResponseDTO dto = new CourseResponseDTO();
        dto.setId(course.getId());
        dto.setName(course.getName());
        dto.setDescription(course.getDescription());
        dto.setUserId(course.getUser().getId());
        return dto;
    }
}
