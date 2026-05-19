interface IConnectable {
    void connectWifi();
}

interface IChargeable {
    void charge();
}

abstract class BaseDevice {
    protected int id;
    protected String name;

    public BaseDevice(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract void turnOn();
    public abstract void turnOff();

    public void displayInfo() {
        System.out.println("Thiết bị [ID: " + id + "] - " + name);
    }
}

class SmartPhoneDevice extends BaseDevice implements IConnectable, IChargeable {
    public SmartPhoneDevice(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + ": Đang khởi động màn hình cảm ứng...");
    }

    @Override
    public void turnOff() {
        System.out.println(name + ": Đang tắt nguồn hoàn toàn.");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + ": Đang dò và kết nối mạng Wifi 5G...");
    }

    @Override
    public void charge() {
        System.out.println(name + ": Đang sạc nhanh qua cổng Type-C.");
    }
}

class LaptopDevice extends BaseDevice implements IConnectable, IChargeable {
    public LaptopDevice(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + ": Đang boot vào hệ điều hành Windows/macOS...");
    }

    @Override
    public void turnOff() {
        System.out.println(name + ": Đang Shut down.");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + ": Đang kết nối Wifi băng tần kép.");
    }

    @Override
    public void charge() {
        System.out.println(name + ": Đang sạc pin bằng củ sạc 65W.");
    }
}

class TelevisionDevice extends BaseDevice implements IConnectable {
    public TelevisionDevice(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + ": Đang bật màn hình hiển thị LED...");
    }

    @Override
    public void turnOff() {
        System.out.println(name + ": Đang tắt màn hình về chế độ Sleep.");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + ": Đang kết nối Wifi để truy cập YouTube/Netflix...");
    }
}

public class MainDeviceManagement {
    public static void main(String[] args) {
        BaseDevice[] devices = new BaseDevice[3];
        devices[0] = new SmartPhoneDevice(101, "iPhone 15 Pro");
        devices[1] = new LaptopDevice(102, "MacBook Pro M3");
        devices[2] = new TelevisionDevice(103, "Smart TV Samsung 4K");

        for (BaseDevice device : devices) {
            device.displayInfo();

            device.turnOn();

            if (device instanceof IConnectable) {
                ((IConnectable) device).connectWifi();
            }

            if (device instanceof IChargeable) {
                ((IChargeable) device).charge();
            }

            device.turnOff();
        }
    }
}