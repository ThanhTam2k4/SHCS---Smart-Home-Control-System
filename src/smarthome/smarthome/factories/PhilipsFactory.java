package smarthome.factories;

import smarthome.Light;

public class PhilipsFactory implements LightFactory {
    public Light createLight() {
        return new Light("Philips");
    }
}
