package com.chetraseng.taskflow_api.repositories;

import com.chetraseng.taskflow_api.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

}
