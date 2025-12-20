package org.capstone.chronosapp.userService.DTO;

import org.capstone.chronosapp.userService.entities.JobStatus;

import java.time.LocalDateTime;

public class JobDTO {
    private String name;
    private String cronExpression;
    private String command;
    private boolean runOnce;
    private LocalDateTime runAt;
    private String description;
    private JobStatus status;
    private LocalDateTime createdAt;
    private Long userId;
    private int maxRetries;

    public JobDTO(String name, String cronExpression, String command, boolean runOnce, LocalDateTime runAt, String description, Long userId) {
        this.name = name;
        this.cronExpression = cronExpression;
        this.command = command;
        this.runOnce = runOnce;
        this.runAt = runAt;
        this.description = description;
        this.createdAt = LocalDateTime.now();
        this.userId = userId;
        this.status = JobStatus.PENDING;
        this.maxRetries = 3;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCronExpression() {
        return cronExpression;
    }

    public void setCronExpression(String cronExpression) {
        this.cronExpression = cronExpression;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public int getMaxRetries() {
        return maxRetries;
    }

    public void setMaxRetries(int maxRetries) {
        this.maxRetries = maxRetries;
    }
}
