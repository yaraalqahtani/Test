package com.example.exam.Controller;

import com.example.exam.Api.ApiResponse;
import com.example.exam.Model.Teatchar;
import com.example.exam.Service.TeacharService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacharService teacharService;

    @GetMapping("/get")
    public ResponseEntity<?>get(){
        ArrayList<Teatchar>teatcharArrayList =teacharService.get();
        return ResponseEntity.status(200).body(teatcharArrayList);
    }
@PostMapping("add")
    public ResponseEntity<?>add(@RequestBody@Valid Teatchar teatchar, Errors errors){
        if (errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
    teacharService.add(teatchar);
        return ResponseEntity.status(200).body(new ApiResponse("add is done"));

}
@PutMapping("/update/{id}")
    public ResponseEntity<?>update(@PathVariable String id,@RequestBody @Valid Teatchar teatchar,Errors errors){
    if (errors.hasErrors()){
        String message=errors.getFieldError().getDefaultMessage();
        return ResponseEntity.status(400).body(message);
    }
    boolean isUpdate =teacharService.update(id,teatchar);
    if (isUpdate){
        return ResponseEntity.status(200).body(new ApiResponse("update done"));
    }
    return ResponseEntity.status(400).body(new ApiResponse("not founded"));
}
@DeleteMapping("/delete/{id}")
public  ResponseEntity<?>delete(@PathVariable String id){
        boolean isDelete =teacharService.delete(id);
        if (isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("delete done"));
        }

    return ResponseEntity.status(400).body(new ApiResponse("not founded"));

}

@GetMapping("/byId/{id}")
    public ResponseEntity<?>byId(@PathVariable String id){
        Teatchar teatchar=teacharService.teatcharById(id);
        if(teatchar!=null){
            return ResponseEntity.status(200).body(teatchar);
        }
    return ResponseEntity.status(400).body(new ApiResponse("not founded"));
}
@GetMapping("/bySalary/{salary}")
    public ResponseEntity<?>bySalary(@PathVariable double salary){
        ArrayList<Teatchar>teatchars=teacharService.bySalary(salary);
        if (teatchars.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("empty array"));
        }
        return ResponseEntity.status(200).body(teatchars);
}







}
