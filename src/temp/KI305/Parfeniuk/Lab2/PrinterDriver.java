package temp.KI305.Parfeniuk.Lab2;

public class PrinterDriver {
    public static void main(String[] args) {
        Printer printer = new Printer();
        printer.printStatus();
        printer.printPage();
        printer.refillPaper(10);
        printer.refillInk(20);
        printer.printPages(5);
        printer.changeConnection("WiFi");
        printer.checkInkLevel();
        printer.checkPaperLevel();
        printer.printStatus();
        printer.shutdown();
    }
}
