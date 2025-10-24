package smarthome;

public class Light extends Device {
    private final String name;

    public Light(String name) {
        this.name = name;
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

    public String reportStatus() {
        return String.format("Light[%s] - Thiết bị đã được bật", name, isOn);
    }

    public String toString() {
        return "Light{" + name + "}";
    }
}
