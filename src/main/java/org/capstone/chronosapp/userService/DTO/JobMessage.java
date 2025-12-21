package org.capstone.chronosapp.userService.DTO;

import java.time.LocalDateTime;

public class JobMessage {
    private Long jobId;
    private String name;
    private LocalDateTime runAt;
    private String command;
    private int retryCount;

    public JobMessage(Long jobId, LocalDateTime runAt, String command) {
        this.jobId = jobId;
        this.runAt = runAt;
        this.command = command;
    }
    public JobMessage(Long jobId, LocalDateTime runAt, String command, int retryCount) {
        this.jobId = jobId;
        this.runAt = runAt;
        this.command = command;
        this.retryCount = retryCount;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getRunAt() {
        return runAt;
    }

    public void setRunAt(LocalDateTime runAt) {
        this.runAt = runAt;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }
}
