package smarthome;

import java.util.ArrayList;
import java.util.List;

public class Dashboard implements Observer {
    private final List<String> lastStatuses = new ArrayList<>();

    public void update(String status) {
        // Lưu trạng thái gần nhất (hoặc xử lý UI ở đây)
        lastStatuses.add(status);
        //System.out.println("Cập nhật trạng thái: " + status);
    }

    public void displayAllStatuses() {
        System.out.println("Trạng thái các thiết bị hiện tại:");
        for (String s : lastStatuses) {
            System.out.println(s);
        }
    }
}
