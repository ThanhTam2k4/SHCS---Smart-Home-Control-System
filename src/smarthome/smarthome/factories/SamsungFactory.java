package smarthome.factories;

import smarthome.Camera;

public class SamsungFactory implements CameraFactory {
    public Camera createCamera() {
        return new Camera("Samsung");
    }
}
