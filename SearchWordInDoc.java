import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;

public class SearchWordInDoc {

    private static String extractTextFromPDF(String file) throws IOException {
        try (PDDocument document = Loader.loadPDF(new File(file))) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }

    private static String extractTextFromWord(String file) throws IOException {
        try (FileInputStream fis = new FileInputStream(file);
             XWPFDocument document = new XWPFDocument(fis)) {

            StringBuilder text = new StringBuilder();
            for (XWPFParagraph paragraph : document.getParagraphs()) {
                text.append(paragraph.getText()).append(" ");
            }
            return text.toString();
        }
    }

    public static void main(String[] args) {
        Logger.getLogger("org.apache.pdfbox").setLevel(Level.SEVERE);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the file path (PDF or DOCX): ");
        String filePath = sc.nextLine();

        System.out.print("Enter the word to search: ");
        String word = sc.nextLine();

        try {
            String text = "";
            if (filePath.toLowerCase().endsWith(".pdf")) {
                text = extractTextFromPDF(filePath);
            } else if (filePath.toLowerCase().endsWith(".docx")) {
                text = extractTextFromWord(filePath);
            } else {
                System.out.println("Unsupported File Format. Use PDF or DOCX.");
                return;
            }

            String[] sentences = text.split("(?<=[.!?])\\s+");

            int count = 0;
            int occurrenceNumber = 0;
            Pattern pattern = Pattern.compile("\\b" + Pattern.quote(word) + "\\b", Pattern.CASE_INSENSITIVE);

            for (String sentence : sentences) {
                Matcher matcher = pattern.matcher(sentence);
                boolean foundInSentence = false;

                while (matcher.find()) {
                    count++;
                    foundInSentence = true;
                }

                if (foundInSentence) {
                    occurrenceNumber++;
                    System.out.println("Occurrence " + occurrenceNumber + ": " + sentence.trim());
                }
            }

            System.out.println("\nThe word \"" + word + "\" appears " + count + " times in the file.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
