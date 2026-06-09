class EmailSystem implements EmailNotifier {
@Override
    public void sendEmail(String message) {
        System.out.println("Mengirim notifikasi via Email: " + message);
    }
}