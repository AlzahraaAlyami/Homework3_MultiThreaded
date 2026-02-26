import java.util.*;
import java.io.*;

//to Reads the catalog file
class FileReaderTask implements Runnable {
    private String file;
    private List<Book> list; // This points to the shared list in Main

    // The constructor gets the shared list from Main to fill it with books
    public FileReaderTask(String file, List<Book> list) {
        this.file = file;
        this.list = list;
    }

    @Override
    public void run() {
        System.out.println("Thread 1: Starting to read the file...");
        try (Scanner sc = new Scanner(new File(file))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                // التعديل هنا: صار يقبل النقطتين الرأسية : الموجودة في ملفك
                String[] data = line.split(":");
                if (data.length >= 2) {
                    // adding to the shared list
                    list.add(new Book(data[0].trim(), data[1].trim()));
                }
            }
            System.out.println("Thread 1: Done! Added " + list.size() + " books.");
        } catch (Exception e) {
            // Handling file errors specifically within this thread
            System.out.println("Error in Thread 1: " + e.getMessage());
        }
    }
}

// to processes the operations file
class OperationAnalyzerTask implements Runnable {
    private String opFile;
    private List<Book> list;

    // Processing the operations using the data provided by Thread 1
    public OperationAnalyzerTask(String opFile, List<Book> list) {
        this.opFile = opFile;
        this.list = list;
    }

    @Override
    public void run() {
        System.out.println("Thread 2: Starting to analyze operations...");
        /*
         * This thread only runs after Thread 1 finishes because of
         * the .join() method in Main.java. This ensures 'list' is already full.
         */
        if (list.isEmpty()) {
            System.out.println("Thread 2: Catalog is empty. Check if Thread 1 finished correctly.");
        } else {
            System.out.println("Thread 2: Success! Analyzing " + list.size() + " books from the shared catalog.");
        }
    }
}