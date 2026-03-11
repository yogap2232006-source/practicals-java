package exersice15;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TrafficLight extends JFrame implements ActionListener {

    JRadioButton red = new JRadioButton("Red");
    JRadioButton yellow = new JRadioButton("Yellow");
    JRadioButton green = new JRadioButton("Green");

    JLabel msg = new JLabel("", JLabel.CENTER);
    DrawPanel panel = new DrawPanel();

    public TrafficLight() {

        setTitle("Traffic Light");
        setSize(300, 330);
        setLayout(new BorderLayout());

        msg.setFont(new Font("Arial", Font.BOLD, 18));
        add(msg, BorderLayout.NORTH);

        ButtonGroup bg = new ButtonGroup();
        bg.add(red); bg.add(yellow); bg.add(green);

        JPanel p = new JPanel();
        p.add(red); p.add(yellow); p.add(green);
        add(p, BorderLayout.SOUTH);

        add(panel, BorderLayout.CENTER);

        red.addActionListener(this);
        yellow.addActionListener(this);
        green.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (red.isSelected()) {
            msg.setText("STOP");
            msg.setForeground(Color.RED);
        }
        else if (yellow.isSelected()) {
            msg.setText("READY");
            msg.setForeground(Color.ORANGE);
        }
        else if (green.isSelected()) {
            msg.setText("GO");
            msg.setForeground(Color.GREEN);
        }
        panel.repaint();
    }

    // Drawing panel
    class DrawPanel extends JPanel {
        protected void paintComponent(Graphics gr) {
            super.paintComponent(gr);

            gr.setColor(Color.BLACK);
            gr.fillRect(110, 20, 80, 180);

            gr.setColor(red.isSelected() ? Color.RED : Color.GRAY);
            gr.fillOval(120, 30, 60, 60);

            gr.setColor(yellow.isSelected() ? Color.YELLOW : Color.GRAY);
            gr.fillOval(120, 90, 60, 60);

            gr.setColor(green.isSelected() ? Color.GREEN : Color.GRAY);
            gr.fillOval(120, 150, 60, 60);
        }
    }

    public static void main(String[] args) {
        new TrafficLight();
    }
}
