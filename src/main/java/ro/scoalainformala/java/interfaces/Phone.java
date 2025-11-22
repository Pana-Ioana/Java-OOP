package ro.scoalainformala.java.interfaces;

public interface Phone {
    public void addContact(String id, String phoneNumber, String firstName, String lastName);
    public void getFirstContact();
    public void getLastContact();
    public void sendMessage(String phoneNumber, String messageContent);
    public void getFirstMessage(String phoneNumber);
    public void getSecondMessage(String phoneNumber);
    public void call(String phoneNumber);
    public void viewHistory();
}
