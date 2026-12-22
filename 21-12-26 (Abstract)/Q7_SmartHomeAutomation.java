
abstract class Device {

    final int deviceId;

    Device(int deviceId) {
        this.deviceId = deviceId;
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device switched OFF");
    }

    void display() {
        System.out.println("Device ID: " + deviceId);
    }
}

class Light extends Device {

    Light(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Light is ON - Brightness activated");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Fan is ON - Rotating");
    }
}

class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("AC is ON - Cooling started");
    }
}

class Q7_SmartHomeAutomation {
    public static void main(String[] args) {

        Light l = new Light(101);
        Fan f = new Fan(102);
        AirConditioner a = new AirConditioner(103);

        System.out.println("LIGHT");
        l.display();
        l.switchOn();
        l.switchOff();

        System.out.println();

        System.out.println("FAN");
        f.display();
        f.switchOn();
        f.switchOff();

        System.out.println();

        System.out.println("AIR CONDITIONER");
        a.display();
        a.switchOn();
        a.switchOff();
    }
}
