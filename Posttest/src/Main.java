import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SIMULASI TRANSAKSI 1 ===");
        PaymentMethod voucher = new GiftVoucher();
        EmailNotifier emailTarget = new EmailSystem();
        
        OrderService order1 = new OrderService(voucher, emailTarget);
        order1.createOrder("ORD-001", 150000);

        System.out.println("=== SIMULASI TRANSAKSI 2 ===");
        PaymentMethod ovoPayment = new Ovo();
        OrderService order2 = new OrderService(ovoPayment, emailTarget);
        order2.createOrder("ORD-002", 75000);
    }
}