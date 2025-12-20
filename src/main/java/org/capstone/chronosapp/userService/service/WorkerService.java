package org.capstone.chronosapp.userService.service;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.capstone.chronosapp.userService.DTO.JobMessage;
import org.capstone.chronosapp.userService.entities.Job;
import org.capstone.chronosapp.userService.entities.JobStatus;
import org.capstone.chronosapp.userService.repository.JobsRepository;
import org.springframework.stereotype.Service;


@Service
public class WorkerService {

    private final JobQueue jobQueue;
    private final JobsRepository jobsRepository;

    public WorkerService(JobQueue jobQueue, JobsRepository jobsRepository) {
        this.jobQueue = jobQueue;
        this.jobsRepository = jobsRepository;
    }

    @PostConstruct
    public void start() {
        new Thread(this::run).start();
    }


    private void run() {
        while (true) {
            try {
                JobMessage msg = jobQueue.consume();
                execute(msg);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Transactional
    public void execute(JobMessage msg) {
        Job job = jobsRepository.findById(msg.getJobId()).orElseThrow();

        try {
            job.setStatus(JobStatus.RUNNING);

            // actual execution
            Runtime.getRuntime().exec(msg.getCommand());

            job.setStatus(JobStatus.COMPLETED);

        } catch (Exception e) {
            handleFailure(job);
        }
    }

    private void handleFailure(Job job) {
        if (job.getRetryCount() < job.getMaxRetryCount()) {
            job.setRetryCount(job.getRetryCount() + 1);
            jobQueue.publish(
                    new JobMessage(job.getId(), job.getRunAt(), job.getCommand(), job.getRetryCount())
            );
        } else {
            job.setStatus(JobStatus.FAILED);
        }
    }
}