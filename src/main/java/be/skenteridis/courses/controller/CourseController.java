package be.skenteridis.courses.controller;

import be.skenteridis.courses.dto.CourseRequestDTO;
import be.skenteridis.courses.dto.CourseResponseDTO;
import be.skenteridis.courses.model.User;
import be.skenteridis.courses.service.CourseService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/courses")
@Validated
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> getCourses() {
        List<CourseResponseDTO> courses = service.getCourses();
        return courses.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(courses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@Positive @PathVariable Long id) {
        return ResponseEntity.ok(service.getCourseById(id));
    }

    @PostMapping
    public ResponseEntity<?> createCourse(@AuthenticationPrincipal User user, @Valid @RequestBody CourseRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createCourse(dto, user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@Positive @PathVariable Long id, @AuthenticationPrincipal User user, @Valid @RequestBody CourseRequestDTO dto) {
        return ResponseEntity.ok(service.updateCourse(dto, id, user.getId()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@Positive @PathVariable Long id, @AuthenticationPrincipal User user) {
        service.deleteCourse(id, user.getId());
        return ResponseEntity.ok(Map.of("success", true, "message", "Course deleted successfully!"));
    }
}
