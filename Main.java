import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Checking if we have the right number of arguments
        if (args.length < 2) {
            System.out.println("Please provide two files: catalog and operations.");
            return;
        }

        // Creating a synchronized list so both threads can share it safely
        List<Book> sharedList = Collections.synchronizedList(new ArrayList<>());

        // Setting up the two threads as requested
        Thread fileThread = new Thread(new FileReaderTask(args[0], sharedList));
        Thread opThread = new Thread(new OperationAnalyzerTask(args[1], sharedList));

        try {
            // Start reading first
            fileThread.start();
            // Wait until thread 1 is completly finished
            fileThread.join();

            // Only start analyzing after reading is done
            opThread.start();
            // Wait for the analysis to finish before ending the program
            opThread.join();

        } catch (InterruptedException e) {
            System.out.println("Main program was interrupted.");
        }

        System.out.println("Program finished successfully.");
    }
}
