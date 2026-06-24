class MySQLConnection implements DatabaseConnection {
    @Override public void simpanDataKRS(String data) { System.out.println("Menyimpan ke MySQL: " + data); }
}