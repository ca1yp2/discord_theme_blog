package com.reactblog.back.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reactblog.back.entity.About;
import com.reactblog.back.entity.Home;
import com.reactblog.back.entity.Portfolio;
import com.reactblog.back.entity.Resume;
import com.reactblog.back.repository.AboutRepository;
import com.reactblog.back.repository.HomeRepository;
import com.reactblog.back.repository.PortfolioRepository;
import com.reactblog.back.repository.ResumeRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class ApiController {

    private final HomeRepository homeRepo;
    private final AboutRepository aboutRepo;
    private final ResumeRepository resumeRepo;
    private final PortfolioRepository portfolioRepo;

    @GetMapping("/home")
    public List<Home> getHome() {
        return homeRepo.findAll();
    }

    @GetMapping("/about")
    public List<About> getAbout() {
        return aboutRepo.findAll();
    }

    @GetMapping("/resume")
    public List<Resume> getResume() {
        return resumeRepo.findAll();
    }

    @GetMapping("/portfolio")
    public List<Portfolio> getPortfolio() {
        return portfolioRepo.findAll();
    }
}
