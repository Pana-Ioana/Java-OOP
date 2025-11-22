package ro.scoalainformala.java.brand.apple;

import ro.scoalainformala.java.abstracts.APhone;

public abstract class Apple extends APhone {
    public Apple(int batteryLife, String imei) {
        super(batteryLife, imei);
    }

    public Apple() {
        super();
    }

}
