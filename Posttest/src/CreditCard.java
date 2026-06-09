class CreditCard implements PaymentMethod, Refundable {
@Override
    public void pay(double amount) {
        System.out.println("Mengeksekusi API Bank untuk pembayaran senilai: " + amount);
    }

@Override
    public void refund(double amount) {
        System.out.println("Melakukan refund kartu kredit senilai: " + amount);
    }
}