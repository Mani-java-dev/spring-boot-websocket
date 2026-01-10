package com.app.websocket.repo;

import com.app.websocket.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users,Integer> {
     @Query(value = "SELECT exists(SELECT 1 FROM users u WHERE u.name = :user)",nativeQuery = true)
     boolean checkUserIsExist(@Param("user") String user);
}
