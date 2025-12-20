package org.capstone.chronosapp.userService.controllers;

import org.capstone.chronosapp.userService.DTO.JobDTO;
import org.capstone.chronosapp.userService.entities.Job;
import org.capstone.chronosapp.userService.service.JobsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
public class jobs {

    @Autowired
    private JobsService jobsService;

    @GetMapping
    public ResponseEntity<Map<String, List<Job>>> getJobs(@RequestParam(value = "userId", required = false) Long userId,
                                                          @RequestParam(value = "jobId", required = false) Long jobId){
        return ResponseEntity.ok(Map.of("Jobs", jobsService.getAllJobs(userId, jobId)));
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
