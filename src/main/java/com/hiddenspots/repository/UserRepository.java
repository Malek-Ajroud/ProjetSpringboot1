package com.hiddenspots.repository;
import java.util.List;
import com.hiddenspots.model.User;
import com.hiddenspots.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByRoleAndRegion(Role role, String region);
}
