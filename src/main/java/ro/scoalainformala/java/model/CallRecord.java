package ro.scoalainformala.java.model;

public class CallRecord {
    private String phoneNumber;

    public CallRecord(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "CallRecord {" +
                "phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
