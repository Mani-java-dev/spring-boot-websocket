package com.app.websocket.entity;


import jakarta.persistence.*;
import lombok.*;


@Entity(name = "websocketUserData")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class WebSocketStorage {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "connection_id")
    private String connectionId;

    @Column(name = "status")
    private String status;

    @Column(name = "connected_time")
    private String connectionTime;

    @Column(name = "logout_time")
    private String logoutTime;
}
