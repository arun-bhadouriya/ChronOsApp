package org.capstone.chronosapp.userService.service;

import jakarta.persistence.EntityNotFoundException;
import org.capstone.chronosapp.userService.DTO.JobDTO;
import org.capstone.chronosapp.userService.Exception.JobNotFoundException;
import org.capstone.chronosapp.userService.entities.Job;
import org.capstone.chronosapp.userService.entities.JobStatus;
import org.capstone.chronosapp.userService.entities.User;
import org.capstone.chronosapp.userService.repository.JobsRepository;
import org.capstone.chronosapp.userService.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class JobsService {
    @Autowired
    private JobsRepository jobsRepository;

    @Autowired
    private UserRepository userRepository;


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

    public Job getJobById(Long jobId) throws JobNotFoundException {
        if(jobId == null) throw new IllegalArgumentException("Job id cannot be null");

        Job job = jobsRepository.findById(jobId).orElse(null);
        if(job == null) throw new JobNotFoundException();
        return jobsRepository.findById(jobId).orElse(null);
    }


    public List<Job> getAllJobsByUserId(Long userId) throws AccessDeniedException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(au -> au.getAuthority().equals("ADMIN"));

        String currUserName = auth.getName();

        User user = userRepository.findUserById(userId);

        if(user == null) throw new EntityNotFoundException("User not found");

        if(!isAdmin && !user.getUsername().equals(currUserName)) {
            throw new AccessDeniedException("You are not authorized to view this resource");
        }

        return jobsRepository.findAllByUser_Id(userId);
    }

    public List<Job> getAllJobs() {
        return jobsRepository.findAll();
    }
}
