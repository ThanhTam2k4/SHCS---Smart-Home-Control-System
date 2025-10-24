package smarthome;

public class Thermostat extends Device {
    private final String name;
    private double temperature = 22.0; // default

    public Thermostat(String name) {
        this.name = name;
    }

    public String reportStatus() {
        return String.format("Thermostat[%s] - Thiết bị đã được bật, Nhiệt độ=%.1f°C", name, temperature);
    }

    public void on() {
     if (!isOn) {                       
        turnOn();
        //System.out.println(name + " turned ON");
    } else {
        System.out.println(name + " is already ON");
    }
}

    public void off() {
     if (isOn) {                          
        turnOff();
        System.out.println(name + " turned OFF");
    } else {
        System.out.println(name + " is already OFF");
    }
}


    public void increaseC() {
        temperature += 0.5;
        notifyObservers();
    }

    public void decreaseC() {
        temperature -= 0.5;
        notifyObservers();
    }

    public String toString() {
        return "Thermostat{" + name + "}";
    }
}
