package com.pluralsight;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;

public class ReceiptWriter {
    private static final String RECEIPT_FOLDER_PATH = "receipts/";

    public static void saveReceipt(Order order) {

        // 1. Generate the full path and file name (yyyyMMdd-hhmmss.txt)
        String fileName = order.getTimestamp() + ".txt";
        Path receiptPath = Paths.get(RECEIPT_FOLDER_PATH, fileName);

        try {
            // Create the 'receipts' directory if it does not already exist.
            Files.createDirectories(receiptPath.getParent());

            // 2. Get the content of the receipt.
            String content = getReceiptContent(order);

            // 3. Write the content to the file using modern Java I/O.
            Files.write(receiptPath, Collections.singletonList(content));

            System.out.println("\n Receipt saved successfully!");
            System.out.println("   File Location: " + receiptPath.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("\n ERROR: Could not save receipt!");
            System.err.println("   Details: " + e.getMessage());
        }
    }

    private static String getReceiptContent(Order order) {
        // Add a final header for a complete receipt look
        String header = "\n=========================================\n";
        header += "           PIZZARING RECEIPT\n";
        header += "Date/Time: " + order.getTimestamp() + "\n";
        header += "=========================================\n";

        // Append the detailed order summary
        String content = order.getOrderSummary();

        return header + content;
    }
}
