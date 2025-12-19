package com.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.entity.User;

public class UserRespository extends JpaRepository<User,Long> {
    public Optional<User>findByUsername(String username);
    public Optional<User>findByEmail(String email);
    public boolean existsByUsername(String username);
    public boolean existsByEmail(String email);
    @Query("SELECT u FROM User u WHERE u.username =? 1 OR u.email=? 2")
    public Optional<User> findByUsernameOrEmail(String username,String email);
    


}
