package be.skenteridis.courses.service;

import be.skenteridis.courses.dto.CourseRequestDTO;
import be.skenteridis.courses.dto.CourseResponseDTO;
import be.skenteridis.courses.exception.CourseNotFoundException;
import be.skenteridis.courses.exception.InvalidCredentialsException;
import be.skenteridis.courses.mapper.CourseMapper;
import be.skenteridis.courses.model.Course;
import be.skenteridis.courses.model.User;
import be.skenteridis.courses.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository repository;
    private final CourseMapper mapper;
    public CourseService(CourseRepository repository) {
        this.repository = repository;
        this.mapper = new CourseMapper();
    }

    public List<CourseResponseDTO> getCourses() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    public CourseResponseDTO getCourseById(Long id) {
        return repository.findById(id).map(mapper::toDTO).orElseThrow(() -> new CourseNotFoundException("Course not found!"));
    }

    private Course getOwnedCourse(Long id, Long userId) {
        Course course = repository.findById(id).orElseThrow(() -> new CourseNotFoundException("Course not found!"));
        if(!course.getUser().getId().equals(userId)) throw new InvalidCredentialsException("You don't own this course!");
        return course;
    }

    public CourseResponseDTO createCourse(CourseRequestDTO dto, User user) {
        Course course = mapper.toCourse(dto);
        course.setUser(user);
        return mapper.toDTO(repository.save(course));
    }

    public CourseResponseDTO updateCourse(CourseRequestDTO dto, Long courseId, Long userId) {
        Course course = getOwnedCourse(courseId, userId);
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        return mapper.toDTO(repository.save(course));
    }

    public void deleteCourse(Long courseId, Long userId) {
        Course course = getOwnedCourse(courseId, userId);
        repository.delete(course);
    }
}
