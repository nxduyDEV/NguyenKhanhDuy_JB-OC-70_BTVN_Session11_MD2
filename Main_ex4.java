// 1. Tạo abstract class Device
abstract class Device {
    protected int id;
    protected String name;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Các phương thức trừu tượng
    abstract void turnOn();
    abstract void turnOff();
}

// 2. Tạo interface Connectable
interface Connectable {
    void connectWifi();
}

// 3. Tạo interface Chargeable
interface Chargeable {
    void charge();
}

// 4. Tạo lớp SmartPhone kế thừa Device, triển khai Connectable và Chargeable
class SmartPhone extends Device implements Connectable, Chargeable {
    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() {
        System.out.println("Điện thoại " + name + " đang khởi động...");
    }

    @Override
    void turnOff() {
        System.out.println("Điện thoại " + name + " đang tắt nguồn.");
    }

    @Override
    public void connectWifi() {
        System.out.println("[\uD83D\uDCF6] " + name + " đã kết nối Wifi.");
    }

    @Override
    public void charge() {
        System.out.println("[\uD83D\uDD0B] " + name + " đang sạc pin.");
    }
}

// 5. Tạo lớp Laptop kế thừa Device, triển khai Connectable và Chargeable
class Laptop extends Device implements Connectable, Chargeable {
    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() {
        System.out.println("Laptop " + name + " đang bật...");
    }

    @Override
    void turnOff() {
        System.out.println("Laptop " + name + " đang tắt (Shut down).");
    }

    @Override
    public void connectWifi() {
        System.out.println("[\uD83D\uDCF6] " + name + " đã kết nối mạng Wifi thành công.");
    }

    @Override
    public void charge() {
        System.out.println("[\uD83D\uDD0B] " + name + " đang cắm sạc.");
    }
}

// 6. Tạo lớp Television kế thừa Device, chỉ triển khai Connectable
class Television extends Device implements Connectable {
    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() {
        System.out.println("Tivi " + name + " đang bật màn hình.");
    }

    @Override
    void turnOff() {
        System.out.println("Tivi " + name + " đã tắt.");
    }

    @Override
    public void connectWifi() {
        System.out.println("[\uD83D\uDCF6] " + name + " đã kết nối Wifi để sẵn sàng xem phim.");
    }
}

// 7. Viết chương trình quản lý
public class Main {
    public static void main(String[] args) {
        // Quản lý danh sách thiết bị bằng mảng Device[]
        Device[] devices = new Device[3];
        devices[0] = new SmartPhone(1, "iPhone 15");
        devices[1] = new Laptop(2, "ThinkPad X1");
        devices[2] = new Television(3, "Samsung Smart TV");

        // Duyệt danh sách thiết bị
        for (Device device : devices) {
            System.out.println("--- Xử lý thiết bị: " + device.name + " ---");
            
            // Bật thiết bị
            device.turnOn();

            // Kiểm tra và kết nối Wifi nếu thiết bị hỗ trợ
            if (device instanceof Connectable) {
                ((Connectable) device).connectWifi();
            }

            // Kiểm tra và sạc pin nếu thiết bị hỗ trợ
            if (device instanceof Chargeable) {
                ((Chargeable) device).charge();
            }

            // Tắt thiết bị
            device.turnOff();
            
            System.out.println();
        }
    }
}// 1. Tạo abstract class Device
abstract class Device {
    protected int id;
    protected String name;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Các phương thức trừu tượng
    abstract void turnOn();
    abstract void turnOff();
}

// 2. Tạo interface Connectable
interface Connectable {
    void connectWifi();
}

// 3. Tạo interface Chargeable
interface Chargeable {
    void charge();
}

// 4. Tạo lớp SmartPhone kế thừa Device, triển khai Connectable và Chargeable
class SmartPhone extends Device implements Connectable, Chargeable {
    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() {
        System.out.println("Điện thoại " + name + " đang khởi động...");
    }

    @Override
    void turnOff() {
        System.out.println("Điện thoại " + name + " đang tắt nguồn.");
    }

    @Override
    public void connectWifi() {
        System.out.println("[\uD83D\uDCF6] " + name + " đã kết nối Wifi.");
    }

    @Override
    public void charge() {
        System.out.println("[\uD83D\uDD0B] " + name + " đang sạc pin.");
    }
}

// 5. Tạo lớp Laptop kế thừa Device, triển khai Connectable và Chargeable
class Laptop extends Device implements Connectable, Chargeable {
    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() {
        System.out.println("Laptop " + name + " đang bật...");
    }

    @Override
    void turnOff() {
        System.out.println("Laptop " + name + " đang tắt (Shut down).");
    }

    @Override
    public void connectWifi() {
        System.out.println("[\uD83D\uDCF6] " + name + " đã kết nối mạng Wifi thành công.");
    }

    @Override
    public void charge() {
        System.out.println("[\uD83D\uDD0B] " + name + " đang cắm sạc.");
    }
}

// 6. Tạo lớp Television kế thừa Device, chỉ triển khai Connectable
class Television extends Device implements Connectable {
    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() {
        System.out.println("Tivi " + name + " đang bật màn hình.");
    }

    @Override
    void turnOff() {
        System.out.println("Tivi " + name + " đã tắt.");
    }

    @Override
    public void connectWifi() {
        System.out.println("[\uD83D\uDCF6] " + name + " đã kết nối Wifi để sẵn sàng xem phim.");
    }
}

// 7. Viết chương trình quản lý
public class Main_ex4 {
    public static void main(String[] args) {
        // Quản lý danh sách thiết bị bằng mảng Device[]
        Device[] devices = new Device[3];
        devices[0] = new SmartPhone(1, "iPhone 15");
        devices[1] = new Laptop(2, "ThinkPad X1");
        devices[2] = new Television(3, "Samsung Smart TV");

        // Duyệt danh sách thiết bị
        for (Device device : devices) {
            System.out.println("--- Xử lý thiết bị: " + device.name + " ---");
            
            // Bật thiết bị
            device.turnOn();

            // Kiểm tra và kết nối Wifi nếu thiết bị hỗ trợ
            if (device instanceof Connectable) {
                ((Connectable) device).connectWifi();
            }

            // Kiểm tra và sạc pin nếu thiết bị hỗ trợ
            if (device instanceof Chargeable) {
                ((Chargeable) device).charge();
            }

            // Tắt thiết bị
            device.turnOff();
            
            System.out.println();
        }
    }
}