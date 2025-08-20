SearchWordInDoc

A Java program to **search for a word** inside **PDF** or **DOCX** files.  
It prints the sentences containing the word along with occurrence numbers and shows the total count.

Features
- Works with both **PDF** and **Word (.docx)** files.
- Uses **Apache PDFBox** for PDF parsing.
- Uses **Apache POI** for Word document parsing.
- Case-insensitive word matching.
- Displays sentence-level occurrences.

Compile Code:
javac -cp ".;lib/*" SearchWordInDoc.java

Run code:

java -cp ".;lib/*" SearchWordInDoc
