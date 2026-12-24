package com.dnd.manager.repository;

import com.dnd.manager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
