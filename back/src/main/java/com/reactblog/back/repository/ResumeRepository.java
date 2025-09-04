package com.reactblog.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reactblog.back.entity.Resume;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {

}
