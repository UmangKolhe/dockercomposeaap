package com.example.docker.service;

import com.example.docker.entity.StudentEntity;
import com.example.docker.model.StudentRequest;
import com.example.docker.model.StudentResponse;
import com.example.docker.repository.DockerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DockerService {
    private final DockerRepository dockerRepository;

    public List<StudentResponse> getListOfStudents(){
      List<StudentEntity> list1 =  dockerRepository.findAll();
           return list1.stream().map(x-> {
           StudentResponse  studentResponse = new StudentResponse();
           studentResponse.setId(x.getId());
           studentResponse.setFirstName(x.getFirstName());
           studentResponse.setLastName(x.getLastName());
           return studentResponse;
       }).collect(Collectors.toList());
    }

public boolean postData(StudentRequest studentRequest){
    StudentEntity  studentEntity = new StudentEntity();
    studentEntity.setFirstName(studentRequest.getFirstName());
    studentEntity.setLastName(studentRequest.getLastName());
   StudentEntity entity = dockerRepository.save(studentEntity);
   if(entity.getId()>0){
        return true;
    }
    return false;
}

}
