package org.example.policeverification01.repo;

import org.example.policeverification01.entity.AuthorityEmail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthorityEmailRepository extends JpaRepository<AuthorityEmail, Long> {
    Optional<AuthorityEmail> findByEmail(String email);
    Optional<AuthorityEmail> findByUserPin(String pin);
}
