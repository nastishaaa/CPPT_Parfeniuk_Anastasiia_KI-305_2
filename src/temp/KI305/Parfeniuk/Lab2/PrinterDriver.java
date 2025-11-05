package temp.KI305.Parfeniuk.Lab2;

import temp.KI305.Parfeniuk.Lab3.MultifunctionalDevice;

public class PrinterDriver {
    public static void main(String[] args) {
        MultifunctionalDevice mfd = new MultifunctionalDevice();

        mfd.printStatus();
        mfd.printPage();
        mfd.refillPaper(10);
        mfd.refillInk(20);
        mfd.printPages(5);
        mfd.changeConnection("WiFi");
        mfd.checkInkLevel();
        mfd.checkPaperLevel();
        mfd.printStatus();
        mfd.scanDocument("TestDoc.pdf");
        mfd.shutdown();
    }
}