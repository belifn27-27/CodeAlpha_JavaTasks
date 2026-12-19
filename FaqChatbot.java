import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FaqChatbot {

    public static String getReply(String userInput, Map<String, String> faqAnswers) {
        if (userInput == null || userInput.trim().isEmpty()) {
            return "Please type a question so I can help.";
        }

        // Convert everything to lowercase and simply remove punctuation
        String cleaned = userInput.toLowerCase();
        cleaned = cleaned.replace("?", "");
        cleaned = cleaned.replace("!", "");
        cleaned = cleaned.replace(".", "");
        cleaned = cleaned.replace(",", "");
        cleaned = cleaned.trim();

        // Search for known keywords
        for (String keyword : faqAnswers.keySet()) {
            if (cleaned.contains(keyword)) {
                return faqAnswers.get(keyword);
            }
        }

        if (cleaned.contains("how are you")) {
            return "I am doing great! Ask me about hours, price, refund, or support.";
        }

        return "I did not understand that. Try asking about hours, price, refund, or support.";
    }

    public static void main(String[] args) {
        Map<String, String> faqAnswers = new HashMap<>();
        faqAnswers.put("hours", "We are open Monday to Friday, 9:00 AM to 6:00 PM.");
        faqAnswers.put("price", "Pricing depends on the plan you pick; basic features start free.");
        faqAnswers.put("refund", "Refunds are available within 14 days of purchase.");
        faqAnswers.put("support", "You can email support at support@example.com.");
        faqAnswers.put("hello", "Hi! Ask me about hours, price, refund, or support.");

        Scanner scanner = new Scanner(System.in);
        System.out.println("FAQ Chatbot started. Type 'exit' to quit.");

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("bye")) {
                System.out.println("Bot: Goodbye!");
                break;
            }

            String reply = getReply(input, faqAnswers);
            System.out.println("Bot: " + reply);
        }

        scanner.close();
    }
}
