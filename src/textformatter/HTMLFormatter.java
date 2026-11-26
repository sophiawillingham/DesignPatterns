package textformatter;

public class HTMLFormatter implements FormattingStrategy {

    @Override
    public String format(String text) {

        // convert special characters into valid html
        String escapedText = text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");

        // convert markdown formatting into html
        escapedText = escapedText
                .replaceAll("\\*\\*(.+?)\\*\\*", "<strong>$1</strong>")
                .replaceAll("\\*(.+?)\\*", "<em>$1</em>");

        // preserve line breaks
        escapedText = escapedText.replace("\n", "<br>");

        return "<html><body><p>" + escapedText
                + "</p></body></html>";
    }
}