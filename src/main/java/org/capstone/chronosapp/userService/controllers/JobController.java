package org.capstone.chronosapp.userService.controllers;

import org.capstone.chronosapp.userService.DTO.JobDTO;
import org.capstone.chronosapp.userService.Exception.JobNotFoundException;
import org.capstone.chronosapp.userService.entities.Job;
import org.capstone.chronosapp.userService.service.JobsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobsService jobsService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<Map<String, List<Job>>> getJobs(){
        return ResponseEntity.ok(Map.of("Jobs", jobsService.getAllJobs()));
    }

    @GetMapping("/{jobId}")
    public ResponseEntity<Job> getJobById(@PathVariable Long jobId) throws JobNotFoundException {
        Job job = jobsService.getJobById(jobId);
        return ResponseEntity.status(HttpStatus.OK).body(job);
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Job>> getJobsByUserId(@PathVariable Long userId) throws AccessDeniedException  {
        return ResponseEntity.ok(jobsService.getAllJobsByUserId(userId));
    }

    @PostMapping
    public ResponseEntity<Map<String, Job>> createJob(@RequestBody JobDTO jobDTO){
        return ResponseEntity.ok(Map.of("Job Created Successfully", jobsService.createJob(jobDTO)));
    }

    @DeleteMapping("/{jobId}")
    public ResponseEntity<String> deleteJob(@PathVariable Long jobId){
        jobsService.deleteJobById(jobId);
        return ResponseEntity.ok("Job deleted Successfully");
    }

    @PutMapping("/{jobId}")
    public ResponseEntity<Job> updateJob(@RequestBody JobDTO jobDTO, @PathVariable Long jobId){
        return ResponseEntity.ok(jobsService.updateJobById(jobId, jobDTO));
    }
}
