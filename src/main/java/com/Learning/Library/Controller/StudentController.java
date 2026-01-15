package com.Learning.Library.Controller;

import com.Learning.Library.model.Student;
import com.Learning.Library.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @GetMapping
    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return studentRepository.save(student);
    }

    @GetMapping("/{id}")
    public Student findStudent(@PathVariable long id){
        return studentRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable long id, @RequestBody Student studentdetails){
        Student student = studentRepository.findById(id).orElse(null);

        if(student != null){
            student.setName(studentdetails.getName());
            student.setEmail(studentdetails.getEmail());

            return studentRepository.save(student);
        }
        return null;

    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable long id){
        Student student = studentRepository.findById(id).orElse(null);

        if(student != null){
            studentRepository.delete(student);
            return "Student Deleted Successfully";
        }
        else
        {
            return null;
        }
    }
}
