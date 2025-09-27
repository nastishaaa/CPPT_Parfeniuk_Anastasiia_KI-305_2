package temp.KI305.Parfeniuk.Lab3;


/**
 * Class MultifunctionalDevice extends Printer.
 * Implements printPage() and adds extra features.
 */
public class MultifunctionalDevice extends KI305.Parfeniuk.Lab3.Printer {

    public MultifunctionalDevice() {
        super();
    }

    @Override
    public void printPage() {
        if (paperTray.hasPaper() && ink.hasInk()) {
            paperTray.usePaper();
            ink.useInk();
            log("MFD printed one page.");
            System.out.println("MFD: Printed one page.");
        } else {
            log("MFD failed to print: no paper or ink.");
            System.out.println("MFD: Cannot print (no paper or ink).");
        }
    }

    public void scanDocument(String docName) {
        log("MFD scanned document: " + docName);
        System.out.println("MFD: Scanned document: " + docName);
    }
}
