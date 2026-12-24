package dev.tukaram.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import dev.tukaram.securityEntity.Users;
@Repository
public interface UserRepository extends JpaRepository<Users,String>{
    Optional<Users> findByUserName(String userName);
}
