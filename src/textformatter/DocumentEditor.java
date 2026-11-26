package textformatter;

public class DocumentEditor {

    private FormattingStrategy strategy;

    public DocumentEditor(FormattingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(FormattingStrategy strategy) {
        this.strategy = strategy;
    }

    public String formatDocument(String text) {
        return strategy.format(text);
    }
}