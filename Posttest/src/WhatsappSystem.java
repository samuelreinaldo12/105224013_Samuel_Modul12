class WhatsAppSystem implements WhatsAppNotifier {
    @Override
    public void sendWhatsApp(String message) {
        System.out.println("Mengirim notifikasi via WhatsApp: " + message);
    }
}