package ro.scoalainformala.java.model;

public class Message {
    private String phoneNumber;
    private String content;
    private String timestamp;

    public Message(String phoneNumber, String messageContent) {
        this.phoneNumber = phoneNumber;
        this.content = messageContent;
        this.timestamp = String.valueOf(System.currentTimeMillis());
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
