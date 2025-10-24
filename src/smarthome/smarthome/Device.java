package smarthome;

import java.util.ArrayList;
import java.util.List;

public abstract class Device implements Subject {
    protected final List<Observer> observers = new ArrayList<>();
    protected boolean isOn = false;

    public void attach(Observer o) {
        if (o != null && !observers.contains(o)) {
            observers.add(o);
        }
    }

    public void detach(Observer o) {
        observers.remove(o);
    }

    public void notifyObservers() {
        String status = reportStatus();
        for (Observer o : new ArrayList<>(observers)) {
            o.update(status);
        }
    }

    public void turnOn() {
        isOn = true;
        //System.err.println("Thiết bị đã được bật");
        notifyObservers();
    }

    public void turnOff() {
        isOn = false;
        System.err.println("Thiết bị đã được tắt");
        notifyObservers();
    }

    public boolean getStatus() {
        return isOn;
    }

    public abstract String reportStatus();
}
