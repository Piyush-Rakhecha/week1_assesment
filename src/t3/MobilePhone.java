package t3;

public class MobilePhone {

    private int batteryLevel;

    public MobilePhone(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public void charge(int amount) {
        batteryLevel += amount;
        if (batteryLevel > 100) {
            batteryLevel = 100;
        }
    }

    public void use(int amount) {
        batteryLevel -= amount;
        if (batteryLevel < 0) {
            batteryLevel = 0;
        }
    }

    public void displayBatteryLevel() {
        System.out.println("Battery Level: " + batteryLevel + "%");
    }
}