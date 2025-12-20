package org.capstone.chronosapp.userService.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    @ManyToOne
    private User user;

    private String command;
    private int retryCount;
    private int maxRetryCount;
    // can be run once / or rucurring :
    // for recurring jobs cronExpression is mandatory
    // for once jobs runAt time needs to be given
    private boolean runOnce;

    // For runnint once
    private LocalDateTime runAt;

    // For recurring jobs
    private String cronExpression;
    private LocalDateTime createdAt;

    public Job(){}
    public Job(String name, String description, JobStatus status, User user, String command, boolean runOnce, LocalDateTime runAt, String cronExpression) {
        this.name = name;
        this.description = description;
        this.status = status;
        this.user = user;
        this.command = command;
        this.runOnce = runOnce;
        this.runAt = runAt;
        this.cronExpression = cronExpression;
        this.createdAt = LocalDateTime.now();
        this.retryCount = 0;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public JobStatus getStatus() {
        return status;
    }

    public void setStatus(JobStatus status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public boolean isRunOnce() {
        return runOnce;
    }

    public void setRunOnce(boolean runOnce) {
        this.runOnce = runOnce;
    }

    public LocalDateTime getRunAt() {
        return runAt;
    }

    public void setRunAt(LocalDateTime runAt) {
        this.runAt = runAt;
    }

    public String getCronExpression() {
        return cronExpression;
    }

    public void setCronExpression(String cronExpression) {
        this.cronExpression = cronExpression;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }

    public int getMaxRetryCount() {
        return maxRetryCount;
    }

    public void setMaxRetryCount(int maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
    }
}
