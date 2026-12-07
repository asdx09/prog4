package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Diák", description = "diák kezelés")
public class StudentController {

    private final StudentService studentService;
    private final ModelMapper modelMapper;

    public StudentController(StudentService studentService, ModelMapper modelMapper) {
        this.studentService = studentService;
        this.modelMapper = modelMapper;
    }


    @GetMapping
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public List<StudentDTO> listAllStudents()
    {
        return this.studentService.listAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public StudentDTO loadStudent(@PathVariable Long id)
    {
        return this.studentService.loadStudent(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public StudentDTO createStudent(@Valid @RequestBody StudentDTO dto)
    {
        return this.studentService.createStudent(this.modelMapper.map(dto, SaveStudentDTO.class));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public StudentDTO editStudent(@PathVariable Long id, @Valid @RequestBody StudentDTO dto)
    {
        return this.studentService.updateStudent(id,this.modelMapper.map(dto, SaveStudentDTO.class));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Kurzusok listázása", description = "Visszaadja az összes kurzust, az archiváltakat is.")
    public void deleteStudent(@PathVariable Long id)
    {
        this.studentService.deleteStudent(id);
    }

}
