package textformatter;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.IOException;

public class TextFormatterGUI extends JFrame {

    private final JTextArea inputArea;
    private final JTextArea previewArea;
    private final JComboBox<String> formatBox;
    private final DocumentEditor editor;

    public TextFormatterGUI() {

        // plain text formatting
        editor = new DocumentEditor(new PlainTextFormatter());

        setTitle("text formatter");

        // set to this size so i could allow room for the input and preview
        setSize(700, 550);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // create the text area
        inputArea = new JTextArea();
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);

        // create preview area
        previewArea = new JTextArea();
        previewArea.setEditable(false);
        previewArea.setLineWrap(true);
        previewArea.setWrapStyleWord(true);

        // formatting options
        String[] formats = {
                "plain text", "html", "markdown", "xml"
        };

        formatBox = new JComboBox<>(formats);

        // create buttons
        JButton boldButton = new JButton("bold");
        JButton italicButton = new JButton("italic");
        JButton saveButton = new JButton("save");
        JButton clearButton = new JButton("clear");

        // formatting controls
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("format:"));
        topPanel.add(formatBox);
        topPanel.add(boldButton);
        topPanel.add(italicButton);

        // organize the input and preview into two rows
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 5, 5));

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(new JLabel("enter your text:"),
                BorderLayout.NORTH);
        inputPanel.add(new JScrollPane(inputArea),
                BorderLayout.CENTER);

        JPanel previewPanel = new JPanel(new BorderLayout());
        previewPanel.add(new JLabel("formatted preview:"),
                BorderLayout.NORTH);
        previewPanel.add(new JScrollPane(previewArea),
                BorderLayout.CENTER);

        textPanel.add(inputPanel);
        textPanel.add(previewPanel);

        // save buttons at the bottom
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(clearButton);
        bottomPanel.add(saveButton);

        // add each section
        add(topPanel, BorderLayout.NORTH);
        add(textPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // update the format when the user changes selection
        formatBox.addActionListener(e -> {
            updateStrategy();
            updatePreview();

            boolean markdown =
                    "markdown".equals(formatBox.getSelectedItem());

            boldButton.setEnabled(markdown);
            italicButton.setEnabled(markdown);
        });

        // only allow bold and italic in markdown mode
        boldButton.setEnabled(false);
        italicButton.setEnabled(false);

        // button clicks
        boldButton.addActionListener(e -> applyMarkdown(true));
        italicButton.addActionListener(e -> applyMarkdown(false));

        clearButton.addActionListener(e -> inputArea.setText(""));
        saveButton.addActionListener(e -> saveFile());

        // update preview
        inputArea.getDocument().addDocumentListener(
                new DocumentListener() {

                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        updatePreview();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        updatePreview();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        updatePreview();
                    }
                });
    }

    // switch to the selected formatting
    private void updateStrategy() {

        String selected = (String) formatBox.getSelectedItem();

        switch (selected) {
            case "html":
                editor.setStrategy(new HTMLFormatter());
                break;

            case "markdown":
                editor.setStrategy(new MarkdownFormatter());
                break;

            case "xml":
                editor.setStrategy(new XMLFormatter());
                break;

            default:
                editor.setStrategy(new PlainTextFormatter());
        }
    }

    // display the formatted text
    private void updatePreview() {
        previewArea.setText(
                editor.formatDocument(inputArea.getText())
        );
    }

    // apply bold or italic formatting
    private void applyMarkdown(boolean bold) {

        String selectedText = inputArea.getSelectedText();

        // make sure the user selected text
        if (selectedText == null || selectedText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "please select some text first.");
            return;
        }

        MarkdownFormatter formatter = new MarkdownFormatter();

        if (bold) {
            inputArea.replaceSelection(formatter.bold(selectedText));
        } else {
            inputArea.replaceSelection(formatter.italic(selectedText));
        }
    }

    // save the document in the format
    private void saveFile() {

        String selected = (String) formatBox.getSelectedItem();
        String extension;

        // choose the correct file extension
        switch (selected) {
            case "html":
                extension = ".html";
                break;

            case "markdown":
                extension = ".md";
                break;

            case "xml":
                extension = ".xml";
                break;

            default:
                extension = ".txt";
        }

        // let the user choose where to save the file
        JFileChooser chooser = new JFileChooser();

        chooser.setSelectedFile(
                new java.io.File("document" + extension)
        );

        if (chooser.showSaveDialog(this)
                == JFileChooser.APPROVE_OPTION) {

            String fileName =
                    chooser.getSelectedFile().getAbsolutePath();

            // add the extension if it is missing
            if (!fileName.toLowerCase().endsWith(extension)) {
                fileName += extension;
            }

            // save the file and handle errors
            try {
                editor.saveDocument(inputArea.getText(), fileName);

                JOptionPane.showMessageDialog(this,
                        "document saved successfully!");

            } catch (IOException e) {
                JOptionPane.showMessageDialog(this,
                        "error saving document: " + e.getMessage());
            }
        }
    }
}