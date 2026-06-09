class LibraryManager {
    private BookSearcher bookSearcher;
    private BorrowProcessor borrowProcessor;
    private FineCalculator fineCalculator;
    private ReceiptFormatter receiptFormatter;

    public LibraryManager(BookSearcher searcher, BorrowProcessor processor, FineCalculator calculator, ReceiptFormatter formatter) {
        this.bookSearcher = searcher;
        this.borrowProcessor = processor;
        this.fineCalculator = calculator;
        this.receiptFormatter = formatter;
    }

    public Book searchBook(String title) {
        return bookSearcher.searchByTitle(title);
    }

    public void borrowBook(Member member, Book book) {
        borrowProcessor.processBorrowing(member, book);
    }

    public String processReturnAndReceipt(BorrowRecord record) {
        double fine = fineCalculator.calculateFine(record);
        return receiptFormatter.formatReceipt(record, fine);
    }
}