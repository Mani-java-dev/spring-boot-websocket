package com.app.websocket.config;

import com.app.websocket.WebsocketHandler.DataWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

import javax.xml.crypto.Data;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {


    private DataWebSocketHandler webSocketHandler;

    public WebSocketConfig(DataWebSocketHandler webSocketHandler){
        this.webSocketHandler=webSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {

        registry.addHandler(webSocketHandler, "/ws/chat")
                .setAllowedOrigins("*");

    }
}
