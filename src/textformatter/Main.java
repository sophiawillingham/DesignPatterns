package textformatter;

public class Main {
    public static void main(String[] args) {
        FormattingStrategy formatter = new PlainTextFormatter();

        String text = "Hello World!";
        System.out.println(formatter.format(text));
    }
}