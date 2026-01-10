package com.app.websocket.WebsocketHandler;

import com.app.websocket.Model.GeneralPayload;
import com.app.websocket.exception.CustomBadRequestException;
import com.app.websocket.repo.UserRepository;
import com.app.websocket.repo.WebSocketRepo;
import com.app.websocket.utility.SupportUtility;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.net.URI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import static com.app.websocket.Constants.Constant.USERNAME;
import static com.app.websocket.utility.SupportUtility.dataExtractor;

@Component
@Slf4j
public class DataWebSocketHandler extends TextWebSocketHandler {

    Set<WebSocketSession> sessions=new HashSet<>();

    Map<String,WebSocketSession> userSessionMap=new ConcurrentHashMap<>();

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SupportUtility supportUtility;

    Gson gson=new Gson();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        Map<String,String> data= SupportUtility.dataExtractor(session);
        session.getAttributes().put(USERNAME,data.get(USERNAME));
        sessions.add(session);
        userSessionMap.put(data.get(USERNAME),session);
        supportUtility.login(session.getAttributes().get(USERNAME).toString(),session.getId());
        log.info("client connected :"+ session.getAttributes().get(USERNAME));
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage textMessage){
        String payload=textMessage.getPayload();
        try{
            GeneralPayload jsonObject=gson.fromJson(payload, GeneralPayload.class);
            log.info("[ Sender: "+session.getAttributes().get(USERNAME).toString()+" ]"+"[ receiver :"+jsonObject.getReceiver()+"]");
            broadcast(jsonObject);
        }catch (Exception e){
            log.error(e.getMessage());
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
           userSessionMap.remove(session.getAttributes().get(USERNAME));
           sessions.remove(session);
           supportUtility.logout(session.getAttributes().get(USERNAME).toString());
           log.info("client disconnected :"+session.getAttributes().get(USERNAME));
    }

    @Override
    public void handleTransportError(WebSocketSession session,
                                     Throwable exception) throws Exception {
        log.error("WebSocket error: " + exception.getMessage());
    }


    private void broadcast(GeneralPayload message) throws Exception {
          if(userRepository.checkUserIsExist(message.getReceiver())) {
              WebSocketSession session = userSessionMap.get(message.getReceiver());
              if (session.isOpen()) {
                  synchronized (session) {
                      session.sendMessage(new TextMessage(message.getMessage()));
                  }
              }
          }else {
              throw new CustomBadRequestException("reciever not found !");
          }
    }

}

