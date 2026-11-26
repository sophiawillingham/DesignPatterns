package textformatter;

public class Main {
    public static void main(String[] args) {
        String text = "Hello World!";

        FormattingStrategy plainFormatter = new PlainTextFormatter();
        FormattingStrategy htmlFormatter = new HTMLFormatter();

        System.out.println(plainFormatter.format(text));
        System.out.println(htmlFormatter.format(text));
    }
}