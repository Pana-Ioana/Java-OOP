package ro.scoalainformala.java.abstracts;

import ro.scoalainformala.java.model.CallRecord;
import ro.scoalainformala.java.model.Contact;
import ro.scoalainformala.java.model.Message;
import ro.scoalainformala.java.interfaces.Phone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class APhone implements Phone {
    protected int batteryLife;
    protected String imei;
    protected List<Contact> contacts = new ArrayList<>();
    protected Map <String, List<Message>> messagesByNumber = new HashMap<>();
    protected List<CallRecord> callHistory = new ArrayList<>();

    public APhone(int batteryLife, String imei) {
        this.batteryLife = batteryLife;
        this.imei = imei;
    }

    public APhone() {

    }

    @Override
    public void addContact(String id, String phoneNumber, String firstName, String lastName) {
        Contact newContact = new Contact(id, phoneNumber, firstName, lastName);
        contacts.add(newContact);
    }

    @Override
    public void getFirstContact() {
        if(!contacts.isEmpty()) {
            Contact firstContact = contacts.getFirst();
            System.out.println("First contact: " + firstContact.toString());
        } else {
            System.out.println("No contacts available.");
        }
    }

    @Override
    public void getLastContact() {
        if (!contacts.isEmpty()) {
            Contact lastContact = contacts.getLast();
            System.out.println("Last contact: " + lastContact.toString());
        } else {
            System.out.println("No contacts available.");
        }
    }

    @Override
    public void sendMessage(String phoneNumber, String messageContent) {
        if(messageContent.length() <= 500 && batteryLife > 0) {
            Message newMessage = new Message(phoneNumber, messageContent);
            messagesByNumber.putIfAbsent(phoneNumber, new ArrayList<>());
            messagesByNumber.get(phoneNumber).add(newMessage);

            batteryLife --;

            System.out.println("Message sent to " + phoneNumber);
        } else if (messageContent.length() > 500) {
            System.out.println("Message exceeds 500 characters limit");
        } else {
            System.out.println("Insufficient battery life to send message");
        }
    }

    @Override
    public void getFirstMessage(String phoneNumber) {
        List<Message> messages = messagesByNumber.get(phoneNumber);
        if(messages != null && !messages.isEmpty()) {
            System.out.println("First message to " + phoneNumber + ": " + messages.getFirst().getContent());
        }
        else {
            System.out.println("No messages found for " + phoneNumber);
        }
    }

    @Override
    public void getSecondMessage(String phoneNumber) {
        List<Message> messages = messagesByNumber.get(phoneNumber);
        if(messages != null && messages.size() >= 2) {
            System.out.println("Second message to " + phoneNumber + ": " + messages.get(1).getContent());
        }
        else {
            System.out.println("No messages found for " + phoneNumber);
        }
    }

    @Override
    public void call(String phoneNumber) {
        CallRecord newCall = new CallRecord(phoneNumber);
        callHistory.add(newCall);

        if(batteryLife == 0) {
            System.out.println("Insufficient battery life to make a call");
            return;
        }

        System.out.println("Calling " + phoneNumber);
        batteryLife -=2;
    }

    @Override
    public void viewHistory() {
        if(!callHistory.isEmpty()) {
            System.out.println("Call History:");
            for(CallRecord record : callHistory) {
                System.out.println(record.toString());
            }
        } else {
            System.out.println("No call history available.");
        }
    }
}
