package com.RCOEM_B4.Nagpur.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.RCOEM_B4.Nagpur.entity.student;

@Repository
public interface StudentRepository extends JpaRepository<student, Integer> {

}