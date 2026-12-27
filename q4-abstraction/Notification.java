//Jayden Baidoo | 22433427, Q4 - Abstraction
public abstract class Notification {
    private final String message;
    private final String recipient;

    public Notification(String recipient, String message) {
        this.message = message;
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public String getRecipient() {
        return recipient;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed: Invalid recipient for " + getChannel() + ".";
        }

        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;

        return "Channel: " + getChannel()
                + " | Recipient: " + recipient
                + " | Message: " + preview
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}