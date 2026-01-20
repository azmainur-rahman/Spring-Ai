package bd.edu.seu.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebController {

    private final ChatClient chatClient;

    public WebController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }


    @GetMapping("/")
    public String home() {
        return "index";
    }


    @PostMapping("/ask")
    public String askAI(@RequestParam String userMessage, Model model) {

        String aiResponse = chatClient.prompt()
                .user(userMessage)
                .call()
                .content();


        model.addAttribute("response", aiResponse);
        model.addAttribute("lastMessage", userMessage);

        return "index";
    }
}