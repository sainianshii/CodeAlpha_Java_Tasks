import java.util.*;

class Chatbot {

    private Map<String, String> knowledgeBase;

    public Chatbot() {
        knowledgeBase = new HashMap<>();
        trainBot();
    }

    // Training the bot with FAQs
    private void trainBot() {
        knowledgeBase.put("hello", "Hello! How can I help you today?");
        knowledgeBase.put("hi", "Hi there! What can I do for you?");
        knowledgeBase.put("how are you", "I'm just a program, but I'm functioning perfectly!");
        knowledgeBase.put("your name", "I am a Java AI Chatbot.");
        knowledgeBase.put("java", "Java is a powerful object-oriented programming language.");
        knowledgeBase.put("bye", "Goodbye! Have a great day!");
        knowledgeBase.put("help", "You can ask me about Java, programming, or greetings.");
    }

    // Basic NLP processing
    public String getResponse(String input) {

        input = input.toLowerCase();

        for (String key : knowledgeBase.keySet()) {
            if (input.contains(key)) {
                return knowledgeBase.get(key);
            }
        }

        return "Sorry, I don't understand that. Can you rephrase?";
    }
}

public class AIChatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Chatbot bot = new Chatbot();

        System.out.println("=== AI Chatbot Started ===");
        System.out.println("Type 'bye' to exit.\n");

        while (true) {
            System.out.print("You: ");
            String userInput = sc.nextLine();

            String response = bot.getResponse(userInput);
            System.out.println("Bot: " + response);

            if (userInput.equalsIgnoreCase("bye")) {
                break;
            }
        }

        System.out.println("Chatbot terminated.");
    }
}

