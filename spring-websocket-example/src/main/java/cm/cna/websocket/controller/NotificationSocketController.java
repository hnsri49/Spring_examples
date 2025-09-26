package cm.cna.websocket.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class NotificationSocketController {

    /**
     * This is not the typical rest controller and we not defining the
     * regular rest endpoint, instead we are creating the message mapping
     * and in turn we are sending the incoming message to the websocket
     * broker we are broadcasting the message to.
     * @param message
     * @return
     */
    @MessageMapping("/sendMessage")
    @SendTo("/topic/notifications")
    public String sendMessage(String message){
        System.out.println(message);
        return message;
    }

}
