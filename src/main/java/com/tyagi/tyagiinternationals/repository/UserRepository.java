package com.tyagi.tyagiinternationals.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tyagi.tyagiinternationals.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    boolean existsByAadhaar(String aadhaar);
    boolean existsByPhone(String phone);

    void deleteByEmail(String email);

   Optional<User> findByEmail(String email);
}
