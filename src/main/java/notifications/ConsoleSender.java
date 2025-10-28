package se.chasacademy;

public class ConsoleSender implements MessageSender {
    @Override
    public void sendMessage(String to, String message) {
        System.out.println("Notification to " + to + ": " + message);
    }
}
