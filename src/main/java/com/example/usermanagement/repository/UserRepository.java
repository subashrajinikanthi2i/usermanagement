package com.example.usermanagement.repository;

import com.example.usermanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    @Query("select u from User u where u.username = :username and u.deleted = false")
    Optional<User> findByUsername(@Param("username") String username);

    @Query("select u from User u where u.email = :email and u.deleted = false")
    Optional<User> findByEmail(@Param("email") String email);

    @Query("select (count(u) > 0) from User u where u.username = :username and u.deleted = false")
    boolean existsByUsername(@Param("username") String username);

    @Query("select (count(u) > 0) from User u where u.email = :email and u.deleted = false")
    boolean existsByEmail(@Param("email") String email);
}


