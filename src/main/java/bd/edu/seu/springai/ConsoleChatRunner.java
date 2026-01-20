package bd.edu.seu.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleChatRunner implements CommandLineRunner {

    private final ChatClient chatClient;
    public ConsoleChatRunner(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Groq AI Chat Started ---");
        System.out.println("Type your message and press Enter. Type 'exit' to quit.");

        while (true) {
            System.out.print("\nYou: ");
            String userInput = scanner.nextLine();

            if ("exit".equalsIgnoreCase(userInput)) {
                System.out.println("Goodbye!");
                break;
            }
            try {
                String response = chatClient.prompt()
                        .user(userInput)
                        .call()
                        .content();

                System.out.println("AI: " + response);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}