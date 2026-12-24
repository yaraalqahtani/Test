package com.example.exam.Controller;

import com.example.exam.Api.ApiResponse;
import com.example.exam.Model.Student;
import com.example.exam.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;


    @GetMapping("/get")
     public ResponseEntity<?>get(){
         ArrayList<Student>studentArrayList=studentService.get();
         return ResponseEntity.status(200).body(studentArrayList);
     }
    @PostMapping("/add")
    public ResponseEntity<?>add(@RequestBody@Valid Student student, Errors errors){
        if (errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        studentService.add(student);
        return ResponseEntity.status(200).body(new ApiResponse("add done"));

    }



    @PutMapping("/update/{id}")
    public ResponseEntity<?>update (@PathVariable String id,@RequestBody@Valid Student student,Errors errors) {
        if (errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdate=studentService.update(id,student);
        if(isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("update done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("not Found"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>delete(@PathVariable String id){
        boolean isDelete =studentService.delete(id);
        if (isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("delete done"));
        }
                return ResponseEntity.status(400).body(new ApiResponse("not Found"));
    }
    @GetMapping("/byname/{name}")
    public ResponseEntity<?>byId(@PathVariable String name){
        Student student=studentService.byName(name);
        if (student!=null){
            return ResponseEntity.status(200).body(student);
        }

        return ResponseEntity.status(400).body(new ApiResponse("not Found"));
    }

@GetMapping("/allStudent/{major}")
    public ResponseEntity<?>allStudent(@PathVariable String major){
        ArrayList<Student>students=studentService.allStudent(major);
        if (students.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("empty array"));
        }
        return ResponseEntity.status(200).body(students);
}









}
