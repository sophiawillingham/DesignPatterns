package textformatter;

public class Main {
    public static void main(String[] args) {

        String text = "Hello World!";

        DocumentEditor editor =
                new DocumentEditor(new PlainTextFormatter());

        System.out.println(editor.formatDocument(text));

        editor.setStrategy(new HTMLFormatter());
        System.out.println(editor.formatDocument(text));

        editor.setStrategy(new MarkdownFormatter());
        System.out.println(editor.formatDocument(text));
    }
}