package org.capstone.chronosapp.userService.repository;

import org.capstone.chronosapp.userService.entities.Job;
import org.capstone.chronosapp.userService.entities.JobStatus;
import org.capstone.chronosapp.userService.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface JobsRepository extends JpaRepository<Job, Long> {
    List<Job> findByUser(User user);

    List<Job> findAllByUser_Id(Long userId);

    void deleteById(Long id);

    List<Job> findAllByRunAtLessThanEqualAndStatus(
            LocalDateTime runAt,
            JobStatus status
    );
}
