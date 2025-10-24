package smarthome;

import smarthome.factories.CameraFactory;
import smarthome.factories.LightFactory;
import smarthome.factories.ThermostatFactory;

import java.util.*;
public class SmartHomeHub {
    private static volatile SmartHomeHub instance;
    private final Map<String, Object> factories = new HashMap<>();
    private final List<Device> devices = new ArrayList<>();

    private SmartHomeHub() {}

    public static SmartHomeHub getInstance() {
        if (instance == null) {
            synchronized (SmartHomeHub.class) {
                if (instance == null) instance = new SmartHomeHub();
            }
        }
        return instance;
    }

    public void registerFactory(String type, String brand, Object factory) {
        String key = makeKey(type, brand);
        factories.put(key, factory);
    }

    public Device createDevice(String type, String brand) {
        String key = makeKey(type, brand);
        Object factory = factories.get(key);
        if (factory == null) {
            throw new IllegalArgumentException("No factory registered for " + type + ":" + brand);
        }

        Device created;
        switch (type.toUpperCase(Locale.ROOT)) {
            case "LIGHT":
                if (!(factory instanceof LightFactory)) {
                    throw new IllegalArgumentException("Factory for " + key + " is not a LightFactory");
                }
                created = ((LightFactory) factory).createLight();
                break;
            case "THERMOSTAT":
                if (!(factory instanceof ThermostatFactory)) {
                    throw new IllegalArgumentException("Factory for " + key + " is not a ThermostatFactory");
                }
                created = ((ThermostatFactory) factory).createThermostat();
                break;
            case "CAMERA":
                if (!(factory instanceof CameraFactory)) {
                    throw new IllegalArgumentException("Factory for " + key + " is not a CameraFactory");
                }
                created = ((CameraFactory) factory).createCamera();
                break;
            default:
                throw new IllegalArgumentException("Unknown type: " + type);
        }
        devices.add(created);
        return created;
    }

    public List<Device> getAllDevices() {
        return Collections.unmodifiableList(devices);
    }

    private String makeKey(String type, String brand) {
        return type.toUpperCase(Locale.ROOT) + ":" + brand;
    }
}
