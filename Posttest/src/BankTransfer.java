class BankTransfer implements PaymentMethod {
@Override
    public void pay(double amount) {
        System.out.println("Memproses transfer bank reguler senilai: " + amount);
    }
}