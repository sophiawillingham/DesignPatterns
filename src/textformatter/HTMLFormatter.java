package textformatter;

public class HTMLFormatter implements FormattingStrategy {

    @Override
    public String format(String text) {
        return "<html><body><p>" + text + "</p></body></html>";
    }
}