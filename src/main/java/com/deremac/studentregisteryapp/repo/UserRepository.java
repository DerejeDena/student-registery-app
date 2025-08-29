package com.deremac.studentregisteryapp.repo;

import com.deremac.studentregisteryapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    @Query("select u.username, u.password from User u WHERE u.username=:username and u.password=:password")
    HashMap<String, String> findUserByUsernameAndPassword(@Param("username")String username, @Param("password")String password);

    User findByUsername(String username);
}
