package com.skillgap.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.skillgap.entity.Job;
import com.skillgap.repository.JobRepository;

@Controller
@RequestMapping("/admin")
public class AdminJobController {

    @Autowired
    private JobRepository jobRepository;

    @GetMapping("/jobs")
    public String viewJobs(Model model) {

        List<Job> jobs =
                jobRepository.findAll();

        model.addAttribute("jobs", jobs);

        return "admin-jobs";
    }

    @GetMapping("/add-job")
    public String addJobPage(Model model) {

        model.addAttribute("job", new Job());

        return "add-job";
    }

    @PostMapping("/save-job")
    public String saveJob(
            @ModelAttribute Job job) {

        jobRepository.save(job);

        return "redirect:/admin/jobs";
    }

    @GetMapping("/delete-job/{id}")
    public String deleteJob(
            @PathVariable Long id) {

        jobRepository.deleteById(id);

        return "redirect:/admin/jobs";
    }
}