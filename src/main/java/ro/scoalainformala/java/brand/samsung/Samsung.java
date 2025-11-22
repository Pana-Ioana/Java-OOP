package ro.scoalainformala.java.brand.samsung;

import ro.scoalainformala.java.abstracts.APhone;

public abstract class Samsung extends APhone {
    public Samsung(int batteryLife, String imei) {
        super(batteryLife, imei);
    }

    public Samsung() {
        super();
    }
}
