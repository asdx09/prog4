package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.lang.annotation.Target;
import java.util.List;

//Ennek kiegészítése, vagy módosítása szükséges lehet, annak függvényében, hogy mi a választott technológia
@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Kurzusok", description = "kurzus kezelés")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService)
    {
        this.courseService = courseService;
    }

    @GetMapping
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public List<CourseDTO> listAllCourses()
    {
        return this.courseService.listAllCourses();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public CourseDTO loadCourse(@PathVariable Long id)
    {
        return this.courseService.loadCourse(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public CourseDTO createCourse(@Valid @RequestBody SaveCourseDTO dto)
    {
        return this.courseService.createCourse(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public CourseDTO editCourse(@PathVariable Long id, @Valid  @RequestBody SaveCourseDTO dto)
    {
        return this.courseService.updateCourse(id,dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public void deleteCourse(@PathVariable Long id)
    {
        this.courseService.deleteCourse(id);
    }


    @GetMapping("/{courseId}/students")
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public List<StudentDTO> listEnrolledStudents(@PathVariable Long courseId)
    {
        return this.courseService.listEnrolledStudents(courseId);
    }

    @PutMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public void enrollStudent(@PathVariable Long studentId,@PathVariable Long courseId)
    {
        this.courseService.enrollStudent(studentId,courseId);
    }

    @DeleteMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public void dropStudent(@PathVariable Long studentId,@PathVariable Long courseId)
    {
        this.courseService.dropStudent(studentId,courseId);
    }
}
