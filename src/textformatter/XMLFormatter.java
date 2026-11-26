package textformatter;

public class XMLFormatter implements FormattingStrategy {

    @Override
    public String format(String text) {
        String escapedText = text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");

        return "<document>" + escapedText + "</document>";
    }
}