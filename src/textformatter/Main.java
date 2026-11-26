package textformatter;

public class Main {
    public static void main(String[] args) {
        String text = "Hello World!";

        FormattingStrategy plainFormatter = new PlainTextFormatter();
        FormattingStrategy htmlFormatter = new HTMLFormatter();
        MarkdownFormatter markdownFormatter = new MarkdownFormatter();

        System.out.println(plainFormatter.format(text));
        System.out.println(htmlFormatter.format(text));
        System.out.println(markdownFormatter.format(text));
        System.out.println(markdownFormatter.bold(text));
        System.out.println(markdownFormatter.italic(text));
    }
}