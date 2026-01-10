package com.app.websocket.Model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Setter
@Getter
public class GeneralPayload {
    private String receiver;
    private String message;
}
