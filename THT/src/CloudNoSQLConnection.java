class CloudNoSQLConnection implements DatabaseConnection {
    @Override public void simpanDataKRS(String data) { System.out.println("Menyimpan ke Cloud NoSQL: " + data); }
}