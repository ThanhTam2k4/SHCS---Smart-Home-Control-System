package smarthome;

import smarthome.factories.PhilipsFactory;
import smarthome.factories.SamsungFactory;
import smarthome.factories.XiaomiFactory;

public class Main {
    public static void main(String[] args) {
        SmartHomeHub hub = SmartHomeHub.getInstance();

        // Register factories
        hub.registerFactory("LIGHT", "Philips", new PhilipsFactory());
        hub.registerFactory("THERMOSTAT", "Xiaomi", new XiaomiFactory());
        hub.registerFactory("CAMERA", "Samsung", new SamsungFactory());

        // Tạo dashboard observer
        Dashboard dashboard = new Dashboard();

        // Tạo devices
        Light philipsLight = (Light) hub.createDevice("LIGHT", "Philips");
        Thermostat xiaomiThermo = (Thermostat) hub.createDevice("THERMOSTAT", "Xiaomi");
        Camera samsungCam = (Camera) hub.createDevice("CAMERA", "Samsung");

        // Attach dashboard to devices
        philipsLight.attach(dashboard);
        xiaomiThermo.attach(dashboard);
        samsungCam.attach(dashboard);

        philipsLight.on();
        xiaomiThermo.on();
        xiaomiThermo.increaseC();
        samsungCam.on();
        samsungCam.use(15);

        // Hiện toàn bộ trạng thái các thiết bị
        dashboard.displayAllStatuses();

        // Hiện trạng thái hiện tại 
        System.out.println("Hub devices:");
        for (Device d : hub.getAllDevices()) {
            System.out.println(" - " + d.reportStatus());
        }
    }
}
