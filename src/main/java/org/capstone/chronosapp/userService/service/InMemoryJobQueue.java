package org.capstone.chronosapp.userService.service;

import org.capstone.chronosapp.userService.DTO.JobDTO;
import org.capstone.chronosapp.userService.DTO.JobMessage;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class InMemoryJobQueue implements JobQueue {
    private final BlockingQueue<JobMessage> queue = new LinkedBlockingQueue<>();

    @Override
    public void publish(JobMessage message) {
        queue.add(message);
    }

    @Override
    public JobMessage consume() throws InterruptedException {
        return queue.take();
    }
}
