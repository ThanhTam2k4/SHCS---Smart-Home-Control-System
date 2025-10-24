package smarthome.factories;

import smarthome.Thermostat;

public class XiaomiFactory implements ThermostatFactory {
    public Thermostat createThermostat() {
        return new Thermostat("Xiaomi");
    }
}
