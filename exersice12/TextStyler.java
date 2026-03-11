package exersice12;
import java.awt.*;
import java.awt.event.*;

public class TextStyler extends Frame implements ActionListener, ItemListener {

    Label lblText, lblSize, lblFont;
    TextField txtInput;
    Button btnApply;
    Choice fontChoice, sizeChoice;
    Checkbox boldCheck, italicCheck;
    TextArea txtDisplay;

    public TextStyler() {
        setTitle("Text Styler");
        setLayout(null); // Using absolute positioning
        setSize(500, 400);
        setVisible(true);

        // Input label and textfield
        lblText = new Label("Enter Text:");
        lblText.setBounds(20, 40, 80, 20);
        add(lblText);

        txtInput = new TextField();
        txtInput.setBounds(110, 40, 300, 20);
        add(txtInput);

        // Font choice
        lblFont = new Label("Font:");
        lblFont.setBounds(20, 80, 50, 20);
        add(lblFont);

        fontChoice = new Choice();
        fontChoice.add("Serif");
        fontChoice.add("SansSerif");
        fontChoice.add("Monospaced");
        fontChoice.add("Dialog");
        fontChoice.setBounds(70, 80, 100, 20);
        fontChoice.addItemListener(this);
        add(fontChoice);

        // Size choice
        lblSize = new Label("Size:");
        lblSize.setBounds(200, 80, 40, 20);
        add(lblSize);

        sizeChoice = new Choice();
        sizeChoice.add("12");
        sizeChoice.add("16");
        sizeChoice.add("20");
        sizeChoice.add("24");
        sizeChoice.add("28");
        sizeChoice.setBounds(240, 80, 60, 20);
        sizeChoice.addItemListener(this);
        add(sizeChoice);

        // Bold and Italic checkboxes
        boldCheck = new Checkbox("Bold");
        boldCheck.setBounds(320, 80, 60, 20);
        boldCheck.addItemListener(this);
        add(boldCheck);

        italicCheck = new Checkbox("Italic");
        italicCheck.setBounds(390, 80, 60, 20);
        italicCheck.addItemListener(this);
        add(italicCheck);

        // Apply button
        btnApply = new Button("Apply Style");
        btnApply.setBounds(200, 120, 100, 30);
        btnApply.addActionListener(this);
        add(btnApply);

        // TextArea to display styled text
        txtDisplay = new TextArea();
        txtDisplay.setBounds(20, 170, 450, 180);
        add(txtDisplay);

        // Window close
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
    }

    // Handle button click
    public void actionPerformed(ActionEvent ae) {
        applyStyle();
    }

    // Handle item changes (optional)
    public void itemStateChanged(ItemEvent ie) {
        // Can update style dynamically when font/size/checkbox changes
    }

    // Method to apply style
    void applyStyle() {
        String text = txtInput.getText();
        if (text.isEmpty()) {
            txtDisplay.setText("Enter some text first!");
            return;
        }

        String fontName = fontChoice.getSelectedItem();
        int fontSize = Integer.parseInt(sizeChoice.getSelectedItem());
        int fontStyle = Font.PLAIN;

        if (boldCheck.getState() && italicCheck.getState()) {
            fontStyle = Font.BOLD + Font.ITALIC;
        } else if (boldCheck.getState()) {
            fontStyle = Font.BOLD;
        } else if (italicCheck.getState()) {
            fontStyle = Font.ITALIC;
        }

        Font font = new Font(fontName, fontStyle, fontSize);
        txtDisplay.setFont(font);
        txtDisplay.setText(text);
    }

    public static void main(String[] args) {
        new TextStyler();
    }
}
