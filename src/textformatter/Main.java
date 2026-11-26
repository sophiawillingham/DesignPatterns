package textformatter;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        String text = "Hello World!";

        DocumentEditor editor =
                new DocumentEditor(new PlainTextFormatter());

        try {
            editor.saveDocument(text, "document.txt");

            editor.setStrategy(new HTMLFormatter());
            editor.saveDocument(text, "document.html");

            editor.setStrategy(new MarkdownFormatter());

            editor.saveDocument(text, "document.md");
            editor.setStrategy(new XMLFormatter());
            editor.saveDocument(text, "document.xml");
            System.out.println(editor.formatDocument(text));

            System.out.println("Documents saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving documents.");
        }
    }
}