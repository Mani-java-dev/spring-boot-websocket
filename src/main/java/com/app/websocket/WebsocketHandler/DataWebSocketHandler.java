package com.app.websocket.WebsocketHandler;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.HashSet;
import java.util.Set;


@Slf4j
public class DataWebSocketHandler extends TextWebSocketHandler {

    Set<WebSocketSession> sessions=new HashSet<>();

    Gson gson=new Gson();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        log.info("client connected :"+ session.getId());
        broadcastUserCount();
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage textMessage){
        String payload=textMessage.getPayload();
        log.info(payload);
        try{
            JsonObject jsonObject=gson.fromJson(payload,JsonObject.class);
            broadcast(jsonObject);
        }catch (Exception e){
            log.error(e.getMessage());
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
           sessions.remove(session);
           log.info("client disconnected :"+session.getId());
           broadcastUserCount();
    }

    @Override
    public void handleTransportError(WebSocketSession session,
                                     Throwable exception) throws Exception {
        System.err.println("WebSocket error: " + exception.getMessage());
    }


    private void broadcast(JsonObject message) throws Exception {
        String jsonString = gson.toJson(message);

        for (WebSocketSession session : sessions) {
            if (session.isOpen()) {
                synchronized (session) {
                    session.sendMessage(new TextMessage(jsonString));
                }
            }
        }
    }

    private void broadcastUserCount() throws Exception {
        JsonObject userCountMessage = new JsonObject();
        userCountMessage.addProperty("type", "user_count");
        userCountMessage.addProperty("count", sessions.size());

        broadcast(userCountMessage);
    }
}

