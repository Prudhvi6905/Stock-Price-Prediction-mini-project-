import java.util.Scanner;

public class CustomerChatbot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Customer Service Chatbot ===");
        System.out.println("Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            String msg = sc.nextLine().toLowerCase();

            if (msg.contains("hi") || msg.contains("hello")) {
                System.out.println("Bot: Hello! How can I help you?");
            }
            else if (msg.contains("working hours")) {
                System.out.println("Bot: Our working hours are 9 AM to 6 PM.");
            }
            else if (msg.contains("order")) {
                System.out.println("Bot: Please provide your Order ID.");
            }
            else if (msg.contains("contact")) {
                System.out.println("Bot: Contact us at support@example.com.");
            }
            else if (msg.contains("bye")) {
                System.out.println("Bot: Thank you for visiting!");
                break;
            }
            else {
                System.out.println("Bot: Sorry, I didn't understand your question.");
            }
        }

        sc.close();
    }
}