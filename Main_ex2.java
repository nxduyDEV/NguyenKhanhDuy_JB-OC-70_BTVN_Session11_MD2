// 1. Tạo interface Refundable
interface Refundable {
    void refund();
}

// 2. Tạo abstract class Payment
abstract class Payment {
    protected double amount;

    // Constructor để khởi tạo số tiền
    public Payment(double amount) {
        this.amount = amount;
    }

    // Phương thức trừu tượng
    abstract void pay();

    // Phương thức in số tiền
    public void printAmount() {
        System.out.println("Số tiền giao dịch: " + amount + " VNĐ");
    }
}

// 3. Lớp CashPayment kế thừa Payment (không implement Refundable)
class CashPayment extends Payment {
    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Thanh toán " + amount + " VNĐ bằng Tiền mặt thành công.");
    }
}

// 4. Lớp CreditCardPayment kế thừa Payment và implement Refundable
class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Thanh toán " + amount + " VNĐ bằng Thẻ tín dụng thành công.");
    }

    @Override
    public void refund() {
        System.out.println("Đã hoàn lại " + amount + " VNĐ vào Thẻ tín dụng.");
    }
}

// 5. Lớp EWalletPayment kế thừa Payment và implement Refundable
class EWalletPayment extends Payment implements Refundable {
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Thanh toán " + amount + " VNĐ bằng Ví điện tử thành công.");
    }

    @Override
    public void refund() {
        System.out.println("Đã hoàn lại " + amount + " VNĐ vào Ví điện tử.");
    }
}

// 6. Viết chương trình test
public class Main_ex2 {
    public static void main(String[] args) {
        // Tạo mảng lưu các đối tượng Payment
        Payment[] payments = new Payment[3];
        payments[0] = new CashPayment(150000.0);
        payments[1] = new CreditCardPayment(500000.0);
        payments[2] = new EWalletPayment(250000.0);

        // Duyệt qua mảng Payment
        for (Payment payment : payments) {
            payment.printAmount(); // In số tiền
            payment.pay();         // Gọi phương thức thanh toán

            // Kiểm tra xem đối tượng có hỗ trợ hoàn tiền không (có implement Refundable không)
            if (payment instanceof Refundable) {
                // Ép kiểu sang Refundable để gọi hàm refund()
                ((Refundable) payment).refund();
            } else {
                System.out.println("Lưu ý: Phương thức thanh toán này không hỗ trợ hoàn tiền.");
            }
            
            System.out.println("--------------------------------------------------");
        }
    }
}