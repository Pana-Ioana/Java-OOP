package ro.scoalainformala.java.program;

import ro.scoalainformala.java.brand.apple.Apple;
import ro.scoalainformala.java.brand.apple.iPhone11;
import ro.scoalainformala.java.brand.apple.iPhone15;
import ro.scoalainformala.java.brand.samsung.Samsung;
import ro.scoalainformala.java.brand.samsung.SamsungGalaxy20;
import ro.scoalainformala.java.brand.samsung.SamsungGalaxy6;
import ro.scoalainformala.java.interfaces.Phone;
import ro.scoalainformala.java.model.Contact;

public class Main {
    public static void main(String[] args) {
       // Phone phone= new Samsung(); // shouldn't compile

        Phone phone = new SamsungGalaxy6();

        phone.addContact("1", "phone number", "first name", "last name");

        phone.addContact("2", "second phone number", "second first name", "second last name");

        phone.getFirstContact();

        phone.getLastContact();

// send a message to the first contact from the previously listed

// max number of characters - 100

        phone.sendMessage("phone number", "message content");

        phone.getFirstMessage("phone number");

        phone.getSecondMessage("phone number");

// make a call to the second contact from the previously listed

        phone.call("second phone number");

        phone.viewHistory();

        System.out.println("---------------------");
        Samsung samsungGalaxy6 = new SamsungGalaxy6();
        Samsung samsungGalaxy20 = new SamsungGalaxy20();

        Apple iPhone15 = new iPhone15();
        Apple iPhone11 = new iPhone11();

        Contact contact1 = new Contact("3", "third phone number", "third first name", "third last name");
        Contact contact2 = new Contact("4", "fourth phone number", "fourth first name", "fourth last name");

        samsungGalaxy6.sendMessage(contact1.getPhoneNumber(), "Hello from Samsung Galaxy 6!");
        iPhone15.call(contact2.getPhoneNumber());
    }

}