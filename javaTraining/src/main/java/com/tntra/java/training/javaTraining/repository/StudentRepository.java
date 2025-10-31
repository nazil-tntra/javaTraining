package com.tntra.java.training.javaTraining.repository;

import com.tntra.java.training.javaTraining.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
