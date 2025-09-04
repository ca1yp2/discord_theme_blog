package com.reactblog.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reactblog.back.entity.Home;

@Repository
public interface HomeRepository extends JpaRepository<Home, Long> {

}
