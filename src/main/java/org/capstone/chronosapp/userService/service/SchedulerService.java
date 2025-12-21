package org.capstone.chronosapp.userService.service;

import jakarta.transaction.Transactional;
import org.capstone.chronosapp.userService.DTO.JobMessage;
import org.capstone.chronosapp.userService.entities.Job;
import org.capstone.chronosapp.userService.entities.JobStatus;
import org.capstone.chronosapp.userService.repository.JobsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SchedulerService {
    private final JobQueue queue;
    private final JobsRepository jobsRepository;
    private static final Logger log = LoggerFactory.getLogger(SchedulerService.class);

    public SchedulerService(JobQueue queue, JobsRepository jobsRepository) {
        this.queue = queue;
        this.jobsRepository = jobsRepository;
    }

    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void scheduleJobs() {
        log.info("Scheduling jobs...");
        System.out.println("Scheduling jobs...");
        List<Job> jobs = jobsRepository.findAllByRunAtLessThanEqualAndStatus(LocalDateTime.now(), JobStatus.PENDING);
        log.info("Found {} jobs to schedule.", jobs.size());
        for(Job job : jobs) {
            log.info("Scheduling job {}.", job.getId());
            queue.publish(new JobMessage(job.getId(), job.getRunAt(), job.getCommand(), job.getRetryCount()));

            job.setStatus(JobStatus.QUEUED);
            jobsRepository.save(job);
            log.info("Job {} scheduled.", job.getId());
        }
    }
}
