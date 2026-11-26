package textformatter;

public class PlainTextFormatter implements FormattingStrategy {

    @Override
    public String format(String text) {

        // remove markdown bold and italic formatting
        return text.replaceAll("\\*\\*(.+?)\\*\\*", "$1")
                .replaceAll("\\*(.+?)\\*", "$1");
    }
}