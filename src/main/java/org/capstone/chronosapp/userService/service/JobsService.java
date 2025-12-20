package org.capstone.chronosapp.userService.service;

import org.capstone.chronosapp.userService.DTO.JobDTO;
import org.capstone.chronosapp.userService.entities.Job;
import org.capstone.chronosapp.userService.entities.JobStatus;
import org.capstone.chronosapp.userService.repository.JobsRepository;
import org.capstone.chronosapp.userService.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class JobsService {
    @Autowired
    private JobsRepository jobsRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Job> getAllJobs(Long userId, Long jobId) {
        if(jobId != null) {
            return List.of(Objects.requireNonNull(jobsRepository.findById(jobId).orElse(null)));
        }
        if(userId != null) {
            return jobsRepository.findAllByUser_Id(userId);
        }
        return jobsRepository.findAll();
    }
//(String name, String description, JobStatus status, User user, String command, boolean runOnce, LocalDateTime runAt, String cronExpression) {
    public Job createJob(JobDTO jobDTO) {
        if(jobDTO.isRunOnce() && jobDTO.getRunAt()==null) {
            System.err.println("Run at time cannot be null for run once job");
            return null;
        }

        if(!jobDTO.isRunOnce() && (jobDTO.getCronExpression()==null || jobDTO.getCronExpression().isBlank())) {
            System.err.println("Cron expression cannot be null for scheduled job");
            return null;
        }

        Job job = new Job(jobDTO.getName(), jobDTO.getDescription(), JobStatus.PENDING,
                userRepository.getUsersById(jobDTO.getUserId()),
                jobDTO.getCommand(), jobDTO.isRunOnce(), jobDTO.getRunAt(), jobDTO.getCronExpression()
        );

        if(jobDTO.getMaxRetries()>0) job.setMaxRetryCount(jobDTO.getMaxRetries());

        return jobsRepository.save(job);
    }

    public void deleteJobById(Long jobId) {
        jobsRepository.deleteById(jobId);
    }

    public Job updateJobById(Long jobId, JobDTO jobDTO) {
        Job job = jobsRepository.findById(jobId).orElse(null);
        if(job==null) {
            System.err.println("Job not found");
            return null;
        }

        if(jobDTO.getName() != null) job.setName(jobDTO.getName());
        if(jobDTO.getDescription()!=null) job.setDescription(jobDTO.getDescription());
        if(jobDTO.getCommand()!=null) job.setCommand(jobDTO.getCommand());
        if(jobDTO.isRunOnce()!= job.isRunOnce()) job.setRunOnce(jobDTO.isRunOnce());
        if(jobDTO.getStatus()!=null) job.setStatus(jobDTO.getStatus());
        if(jobDTO.getRunAt()!=null) job.setRunAt(jobDTO.getRunAt());
        if(jobDTO.getCronExpression()!=null) job.setCronExpression(jobDTO.getCronExpression());

        return jobsRepository.save(job);
    }
}
