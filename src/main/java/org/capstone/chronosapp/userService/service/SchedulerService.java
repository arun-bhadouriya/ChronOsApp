package org.capstone.chronosapp.userService.service;

import jakarta.transaction.Transactional;
import org.capstone.chronosapp.userService.DTO.JobMessage;
import org.capstone.chronosapp.userService.entities.Job;
import org.capstone.chronosapp.userService.entities.JobStatus;
import org.capstone.chronosapp.userService.repository.JobsRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SchedulerService {
    private final JobQueue queue;
    private final JobsRepository jobsRepository;

    public SchedulerService(JobQueue queue, JobsRepository jobsRepository) {
        this.queue = queue;
        this.jobsRepository = jobsRepository;
    }

    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void scheduleJobs() {
        List<Job> jobs = jobsRepository.findAllByRunAtLessThanEqualAndStatus(LocalDateTime.now(), JobStatus.PENDING);

        for(Job job : jobs) {
            queue.publish(new JobMessage(job.getId(), job.getRunAt(), job.getCommand(), job.getRetryCount()));
            job.setStatus(JobStatus.QUEUED);
            jobsRepository.save(job);
            System.out.println("JOBID : "  + job.getId() + " , queued.");
        }
    }
}
