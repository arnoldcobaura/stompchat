package com.enterprise.app.stompchat;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    @MessageMapping("/chat") // Los clientes envían a /app/chat
    @SendTo("/topic/messages") // Todos suscritos a /topic/messages recibirán el mensaje
    public String sendMessage(String message) throws Exception {
        return "Usuario dice: " + message;
    }
}
