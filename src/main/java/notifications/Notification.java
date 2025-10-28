package se.chasacademy;

public class Notification {
    private final MessageSender sender;

    public Notification(MessageSender sender) {
        this.sender = sender; // injektion av interface
    }

    public void notifyCustomer(String customerEmail, String message) {
        sender.sendMessage(customerEmail, message);
        System.out.println("");
    }
}
