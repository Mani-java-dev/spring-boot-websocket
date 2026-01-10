package com.app.websocket.repo;

import com.app.websocket.entity.WebSocketStorage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface WebSocketRepo extends JpaRepository<WebSocketStorage,Integer> {

      @Query(value = "SELECT * FROM websocket_user_data WHERE user_name= :username",nativeQuery = true)
      Optional<WebSocketStorage> getUserByUserName(@Param("username")String username);
}
