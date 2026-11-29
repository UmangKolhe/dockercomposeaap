package com.example.docker.repository;

import com.example.docker.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DockerRepository extends JpaRepository<StudentEntity , Long>{
}
