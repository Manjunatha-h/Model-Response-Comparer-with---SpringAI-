package com.allout.SpringAI;


import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/anthropic")
@RestController
@CrossOrigin("*")
public class AnthropicAPIController {

//    private AnthropicChatModel openAiChatModel;
//
//    public AnthropicAPIController(AnthropicChatModel openAiChatModel){
//        this.openAiChatModel = openAiChatModel;
//    }

    //
     // we can use chatclient for more flexible work with models
    //

    private ChatClient chatClient;

    public AnthropicAPIController(AnthropicChatModel chatModel){
        this.chatClient = ChatClient.create(chatModel);
    }

    @GetMapping("{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
        try {
            String response = chatClient.prompt(message).call().content(); // to work where we need metadata also
            return ResponseEntity.ok(response);
        }catch(Exception e){
            return ResponseEntity.ok("its okk man NO MONEY NO PARTY");
        }
    }
}
