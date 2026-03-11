package exersice13;
import java.awt.*;
import java.awt.event.*;

public class MouseEventDemo extends Frame {

    String message = ""; // Message to display at center

    public MouseEventDemo() {
        setTitle("Mouse Event Demo");
        setSize(500, 400);
        setVisible(true);

        // Initialize message as "Mouse Entered"
        message = "Mouse Entered";

        // Add mouse listener using adapter
        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                message = "Mouse Clicked";
                repaint();
            }

            public void mousePressed(MouseEvent e) {
                message = "Mouse Pressed";
                repaint();
            }

            public void mouseReleased(MouseEvent e) {
                message = "Mouse Released";
                repaint();
            }

            public void mouseEntered(MouseEvent e) {
                message = "Mouse Entered";
                repaint();
            }

            public void mouseExited(MouseEvent e) {
                message = "Mouse Exited";
                repaint();
            }
        });

        // Add mouse motion listener using adapter
        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                message = "Mouse Dragged";
                repaint();
            }

            public void mouseMoved(MouseEvent e) {
                message = "Mouse Moved";
                repaint();
            }
        });

        // Close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
    }

    // Paint method to display message at center
    public void paint(Graphics g) {
        Font font = new Font("Arial", Font.BOLD, 24);
        g.setFont(font);

        int width = getWidth();
        int height = getHeight();

        FontMetrics fm = g.getFontMetrics();
        int msgWidth = fm.stringWidth(message);
        int msgHeight = fm.getHeight();

        g.drawString(message, (width - msgWidth) / 2, (height + msgHeight) / 2 - 10);
    }

    public static void main(String[] args) {
        new MouseEventDemo();
    }
}
