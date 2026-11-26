package textformatter;

public class PlainTextFormatter implements FormattingStrategy {

    @Override
    public String format(String text) {
        return text;
    }
}