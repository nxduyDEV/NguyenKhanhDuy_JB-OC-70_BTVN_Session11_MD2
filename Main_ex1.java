// 1. Tạo interface Drawable
interface Drawable {
    void draw();
}

// 2. Tạo abstract class Shape
abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    // Các phương thức trừu tượng
    abstract double getArea();
    abstract double getPerimeter();

    // Phương thức in thông tin
    public void displayInfo() {
        System.out.println("Tên hình: " + name);
    }
}

// 3. Tạo lớp Rectangle kế thừa Shape và implement Drawable
class Rectangle extends Shape implements Drawable {
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    double getArea() {
        return width * height;
    }

    @Override
    double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void draw() {
        System.out.println("Đã vẽ hình chữ nhật có kích thước " + width + "x" + height);
    }
}

// 4. Tạo lớp Circle kế thừa Shape và implement Drawable
class Circle extends Shape implements Drawable {
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void draw() {
        System.out.println("Đã vẽ hình tròn với bán kính " + radius);
    }
}

// 5. Viết chương trình chính
public class Main_ex1 {
    public static void main(String[] args) {
        // Tạo mảng Shape
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle("Hình Chữ Nhật A", 5.0, 3.0);
        shapes[1] = new Circle("Hình Tròn B", 4.0);

        // Duyệt mảng và in thông tin
        for (Shape shape : shapes) {
            shape.displayInfo(); // In tên hình
            
            // In diện tích và chu vi (làm tròn 2 chữ số thập phân cho đẹp)
            System.out.printf("Diện tích: %.2f\n", shape.getArea());
            System.out.printf("Chu vi: %.2f\n", shape.getPerimeter());

            // Kiểm tra và ép kiểu để gọi hàm draw() của interface Drawable
            if (shape instanceof Drawable) {
                ((Drawable) shape).draw();
            }
            
            System.out.println("-------------------------");
        }
    }
}