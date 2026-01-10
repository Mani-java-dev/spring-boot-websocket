package com.app.websocket.utility;

import com.app.websocket.Constants.Constant;
import com.app.websocket.entity.WebSocketStorage;
import com.app.websocket.exception.CustomBadRequestException;
import com.app.websocket.repo.UserRepository;
import com.app.websocket.repo.WebSocketRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

import javax.swing.text.html.Option;
import java.net.URI;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class SupportUtility {

    @Autowired
    private WebSocketRepo connectedUserData;

    @Autowired
    private UserRepository userRepository;

    public static Map<String,String> dataExtractor(WebSocketSession session){
        Map<String,String> result=new HashMap<>();
        URI socketURI= session.getUri();
        String endpoinWithParam=socketURI.getQuery();
        String[] queryList=endpoinWithParam.split("&");
        for(String singleParam:queryList){
            String[] payload=singleParam.split("=");
            result.put(payload[0],payload[1]);
        }
        return result;
    }

    public WebSocketStorage login(String username,String sessionId){
        if(userRepository.checkUserIsExist(username)) {
            Optional<WebSocketStorage> existingUser=connectedUserData.getUserByUserName(username);
            if(existingUser.isPresent()){
                existingUser.get().setConnectionId(sessionId);
                existingUser.get().setStatus(Constant.ONLINE);
                existingUser.get().setConnectionTime(new Date().toString());
                return connectedUserData.save(existingUser.get());
            }else {
                WebSocketStorage userData = WebSocketStorage.builder()
                        .connectionId(sessionId)
                        .userName(username)
                        .connectionTime(new Date().toString())
                        .status(Constant.ONLINE)
                        .build();
                return connectedUserData.save(userData);
            }
        }else {
            throw new CustomBadRequestException("user not found !");
        }
    }

    public WebSocketStorage logout(String username){
        if(userRepository.checkUserIsExist(username)) {
            Optional<WebSocketStorage> existingUser=connectedUserData.getUserByUserName(username);
            if(existingUser.isPresent()){
                existingUser.get().setLogoutTime(new Date().toString());
                existingUser.get().setStatus(Constant.OFFLINE);
               return connectedUserData.save(existingUser.get());
            }
        }else {
            throw new CustomBadRequestException("user not found !");
        }
        return null;
    }


}
