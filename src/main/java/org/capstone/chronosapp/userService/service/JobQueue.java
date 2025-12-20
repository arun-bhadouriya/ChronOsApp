package org.capstone.chronosapp.userService.service;

import org.capstone.chronosapp.userService.DTO.JobMessage;

public interface JobQueue {
    void publish(JobMessage message);
    JobMessage consume() throws InterruptedException;
}
