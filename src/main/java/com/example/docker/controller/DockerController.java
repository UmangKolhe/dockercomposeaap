package com.example.docker.controller;

import com.example.docker.model.StudentRequest;
import com.example.docker.model.StudentResponse;
import com.example.docker.service.DockerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class DockerController {

    private final DockerService dockerService;

    @GetMapping("/getList")
    public ResponseEntity<List<StudentResponse>> getStudentList(){
        return new ResponseEntity<>(dockerService.getListOfStudents(), HttpStatus.OK);
    }
    @PostMapping("/postData")
    public String postStudentData(@RequestBody StudentRequest studentRequest){
        boolean res = dockerService.postData(studentRequest);
        if(res){
            return "success";
        }
        return "fail";
    }
}
