package org.capstone.chronosapp.userService.repository;


import org.capstone.chronosapp.userService.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsernameAndPassword(String username, String password);

    User findByUsername(String username);

    User getUsersById(Long id);

    User findUserById(Long id);
}
