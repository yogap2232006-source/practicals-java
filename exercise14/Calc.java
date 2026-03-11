package exercise14;
import java.awt.*;
import java.awt.event.*;

public class Calc extends Frame implements ActionListener {

    TextField tf = new TextField();
    double a, b;
    char op;

    public Calc() {

        setTitle("Calculator");
        setSize(250, 300);
        setLayout(new BorderLayout());

        tf.setEditable(false);
        add(tf, BorderLayout.NORTH);

        Panel p = new Panel(new GridLayout(4, 4));

        String[] keys = {
            "7","8","9","+",
            "4","5","6","-",
            "1","2","3","*",
            "C","0","=","%"
        };

        for (String k : keys) {
            Button b = new Button(k);
            b.addActionListener(this);
            p.add(b);
        }

        add(p, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String s = e.getActionCommand();

        if (s.charAt(0) >= '0' && s.charAt(0) <= '9')
            tf.setText(tf.getText() + s);

        else if (s.equals("C"))
            tf.setText("");

        else if (s.equals("=")) {
            try {
                b = Double.parseDouble(tf.getText());
                switch (op) {
                    case '+': tf.setText("" + (a + b)); break;
                    case '-': tf.setText("" + (a - b)); break;
                    case '*': tf.setText("" + (a * b)); break;
                    case '%':
                        if (b == 0) throw new ArithmeticException();
                        tf.setText("" + (a % b));
                }
            } catch (Exception ex) {
                tf.setText("Error");
            }
        }

        else {
            a = Double.parseDouble(tf.getText());
            op = s.charAt(0);
            tf.setText("");
        }
    }

    public static void main(String[] args) {
        new Calc();
    }
}
