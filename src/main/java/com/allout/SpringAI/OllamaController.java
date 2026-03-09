package com.allout.SpringAI;


import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/ollama")
@RestController
@CrossOrigin("*")
public class OllamaController {

    @Autowired
    private OllamaChatModel ollamaChatModel;
//    ---> this also works but constructor one is preffred in single contructor

    //=================================================================
            //    private OpenAiChatModel openAiChatModel;
            //
            //    public OpenAPIController(OpenAiChatModel openAiChatModel){
            //        this.openAiChatModel = openAiChatModel;
            //    }
    //============================================================================

    @GetMapping("{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
       try {
            String response = ollamaChatModel.call(message);
           return ResponseEntity.ok(response);
        }catch(Exception e){
           return ResponseEntity.ok("its okk man NO MONEY NO PARTY");
       }

    }
}
