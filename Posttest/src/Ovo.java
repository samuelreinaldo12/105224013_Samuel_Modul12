class Ovo implements PaymentMethod {
@Override
public void pay(double amount) {
    System.out.println("Memanggil API OVO untuk pembayaran senilai: " + amount);
    }
}