package textformatter;

public class MarkdownFormatter implements FormattingStrategy {

    @Override
    public String format(String text) {
        return text;
    }

    public String bold(String text) {
        return "**" + text + "**";
    }

    public String italic(String text) {
        return "*" + text + "*";
    }
}