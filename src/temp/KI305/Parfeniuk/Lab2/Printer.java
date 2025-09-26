package temp.KI305.Parfeniuk.Lab2;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Class Printer represents a printer device with basic functionality.
 * It logs all actions into a file for monitoring.
 */
public class Printer {
    private PaperTray paperTray;
    private Ink ink;
    private Connection connection;

    private FileWriter logWriter;

    /**
     * Constructor with default values.
     */
    public Printer() {
        this.paperTray = new PaperTray(100);
        this.ink = new Ink(100);
        this.connection = new Connection("USB");
        try {
            logWriter = new FileWriter("printer_log.txt", true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Constructor with custom fields.
     */
    public Printer(PaperTray paperTray, Ink ink, Connection connection) {
        this.paperTray = paperTray;
        this.ink = ink;
        this.connection = connection;
        try {
            logWriter = new FileWriter("printer_log.txt", true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // -------- Methods (10+) ---------

    /** Prints a single page */
    public void printPage() {
        if (paperTray.hasPaper() && ink.hasInk()) {
            paperTray.usePaper();
            ink.useInk();
            log("Printed one page.");
        } else {
            log("Failed to print: no paper or ink.");
        }
    }

    /** Prints multiple pages */
    public void printPages(int count) {
        for (int i = 0; i < count; i++) {
            printPage();
        }
    }

    /** Refills paper tray */
    public void refillPaper(int amount) {
        paperTray.addPaper(amount);
        log("Refilled paper tray by " + amount);
    }

    /** Refills ink */
    public void refillInk(int amount) {
        ink.addInk(amount);
        log("Refilled ink by " + amount);
    }

    /** Changes connection type */
    public void changeConnection(String type) {
        connection.setType(type);
        log("Connection changed to " + type);
    }

    /** Checks ink level */
    public int checkInkLevel() {
        log("Checked ink level: " + ink.getLevel());
        return ink.getLevel();
    }

    /** Checks paper level */
    public int checkPaperLevel() {
        log("Checked paper level: " + paperTray.getCount());
        return paperTray.getCount();
    }

    /** Prints current status */
    public void printStatus() {
        String status = "Printer status - Paper: " + paperTray.getCount() + ", Ink: " + ink.getLevel() + ", Connection: " + connection.getType();
        log(status);
        System.out.println(status);
    }

    /** Shuts down printer */
    public void shutdown() {
        log("Printer shut down.");
        closeLog();
    }

    /** Writes log to file */
    private void log(String message) {
        try {
            logWriter.write(message + "\n");
            logWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Closes log file safely */
    private void closeLog() {
        try {
            if (logWriter != null) {
                logWriter.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ---------- Inner classes ----------

    /** Represents paper tray */
    static class PaperTray {
        private int count;
        public PaperTray(int count) { this.count = count; }
        public void usePaper() { if (count > 0) count--; }
        public void addPaper(int n) { count += n; }
        public boolean hasPaper() { return count > 0; }
        public int getCount() { return count; }
    }

    /** Represents ink container */
    static class Ink {
        private int level;
        public Ink(int level) { this.level = level; }
        public void useInk() { if (level > 0) level--; }
        public void addInk(int n) { level += n; }
        public boolean hasInk() { return level > 0; }
        public int getLevel() { return level; }
    }

    /** Represents connection type */
    static class Connection {
        private String type;
        public Connection(String type) { this.type = type; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
    }
}


