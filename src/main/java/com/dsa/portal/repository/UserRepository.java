package com.dsa.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dsa.portal.entities.User;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);

    @Query("SELECT u from User u Where u.status = com.dsa.portal.constants.UserStatus.ACTIVE")
    List<User> findAllActiveUsers();

    @Query("SELECT u FROM User u WHERE u.id = :id AND u.status = com.dsa.portal.constants.UserStatus.ACTIVE")
    Optional<User> findById(Integer id);
}
