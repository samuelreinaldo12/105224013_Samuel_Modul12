class OrderService {
    private PaymentMethod paymentMethod;
    private EmailNotifier emailNotifier;

    public OrderService(PaymentMethod paymentMethod, EmailNotifier emailNotifier) {
        this.paymentMethod = paymentMethod;
        this.emailNotifier = emailNotifier;
    }

    public void createOrder(String orderId, double amount) {
        System.out.println("Menyimpan data pesanan pelanggan langsung untuk ID: " + orderId);
        paymentMethod.pay(amount);
        emailNotifier.sendEmail("Resi untuk pesanan " + orderId + " telah diterbitkan.");
    }
}