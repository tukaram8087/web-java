package org.bits.boot.rest.bookapp.repository;

import java.util.Optional;
import org.bits.boot.rest.bookapp.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users, String> {
    Optional<Users> findByUserName(String userName);
}
