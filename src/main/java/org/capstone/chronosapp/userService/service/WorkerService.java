package org.capstone.chronosapp.userService.service;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.capstone.chronosapp.userService.DTO.JobMessage;
import org.capstone.chronosapp.userService.entities.Job;
import org.capstone.chronosapp.userService.entities.JobStatus;
import org.capstone.chronosapp.userService.repository.JobsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;


@Service
public class WorkerService {

    private final JobQueue jobQueue;
    private final JobsRepository jobsRepository;
    private static final Logger log = LoggerFactory.getLogger(WorkerService.class);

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
        log.info("Executing job {}", msg.getJobId());
        Job job = jobsRepository.findById(msg.getJobId()).orElseThrow();

        try {
            job.setStatus(JobStatus.RUNNING);

            // actual execution
            ProcessBuilder pb = new ProcessBuilder("sh", "-c", msg.getCommand());

            pb.redirectErrorStream(true);

            pb.redirectOutput(
                    ProcessBuilder.Redirect.appendTo(
                            new File("output.txt").toPath().toFile()
                    )
            );

            Process process = pb.start();
            int exitCode = process.waitFor();

            job.setStatus(JobStatus.COMPLETED);
            log.info("Job {} completed successfully", msg.getJobId());
        } catch (Exception e) {
            log.error("Job {} failed", msg.getJobId(), e);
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
        jobsRepository.save(job);
    }
}