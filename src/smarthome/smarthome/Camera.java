package smarthome;

public class Camera extends Device {
    private final String name;
    private int battery = 100; 

    public Camera(String name) {
        this.name = name;
    }

    public void on() {
    if (battery <= 0) {
        System.out.println(name + " cannot turn on: battery empty");
    } else if (!isOn) {
        turnOn();
        System.out.println(name + " turned ON");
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
    public void use(int drain) {
        battery = Math.max(0, battery - Math.abs(drain));
        notifyObservers();
    }

    public String reportStatus() {
        return String.format("Camera[%s] - Thiết bị đã được bật, Pin=%d%%", name, battery);
    }

    public String toString() {
        return "Camera{" + name + "}";
    }
}
