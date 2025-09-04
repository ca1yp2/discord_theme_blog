package com.reactblog.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reactblog.back.entity.About;

@Repository
public interface AboutRepository extends JpaRepository<About, Long> {

}
