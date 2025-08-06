package model;

public class Message {
    private int messageId;
    private int userId;
    private String username;
    private String messageContent;

    // Constructors
    public Message() {
    }

    public Message(int userId, String username, String messageContent) {
        this.userId = userId;
        this.username = username;
        this.messageContent = messageContent;
    }

    // Getters and setters
    public int getMessageId() {
        return messageId;
    }

    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getMessageContent() {
        return messageContent;
    }

    public void setMessageContent(String messageContent) {
        this.messageContent = messageContent;
    }
}
