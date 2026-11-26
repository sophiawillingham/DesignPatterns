package textformatter;

import java.io.FileWriter;
import java.io.IOException;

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

    public void saveDocument(String text, String fileName)
            throws IOException {

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(formatDocument(text));
        }
    }
}