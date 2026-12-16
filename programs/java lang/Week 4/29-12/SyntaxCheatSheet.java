// Syntax cheat sheet 4.2 (Tue 29 Dec 2026): 2D graphics, 2D animations, How to Create Database, How to Connect to Databases, A Very Dangerous Command, How To Create Tables, Creating Tables Without Constraints, Creating Tables with Constraints.
// Only syntax shown in the video segments of the day: Bro Code: Java Swing GUI Full Course ☕ from 4:11:38 to 4:48:33; freeCodeCamp: Learn PostgreSQL Tutorial - Full Course for Beginners from 0:30:15 to 0:55:55.
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class SyntaxCheatSheet4_2
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("2D graphics");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new MyPanel());
        frame.pack();
        frame.setLocationRelativeTo(null);                 // opens in the centre of the screen
        frame.setVisible(true);
    }


    // 1. 2D graphics: paint, Graphics2D, shapes, text, image (4:11:38)
    static class MyPanel extends JPanel
    {
        Image image = new ImageIcon("image.png").getImage();

        MyPanel()
        {
            this.setPreferredSize(new Dimension(500, 500));
        }

        public void paint(Graphics g)                      // Swing calls this whenever the panel is drawn
        {
            Graphics2D g2D = (Graphics2D) g;               // Graphics2D has more drawing methods
            g2D.drawImage(image, 380, 380, null);
            g2D.setPaint(Color.blue);
            g2D.setStroke(new BasicStroke(5));             // line thickness
            g2D.drawLine(0, 0, 500, 500);                  // x1, y1, x2, y2
            g2D.setPaint(Color.pink);
            g2D.drawRect(0, 0, 100, 200);                  // outline only
            g2D.fillRect(0, 0, 100, 200);                  // filled
            g2D.setPaint(Color.orange);
            g2D.drawOval(0, 0, 100, 100);
            g2D.fillOval(0, 0, 100, 100);
            g2D.setPaint(Color.red);
            g2D.drawArc(0, 0, 100, 100, 0, 180);           // start angle, arc angle
            g2D.fillArc(0, 0, 100, 100, 0, 180);
            int[] xPoints = {150, 250, 350};
            int[] yPoints = {300, 150, 300};
            g2D.setPaint(Color.yellow);
            g2D.drawPolygon(xPoints, yPoints, 3);
            g2D.fillPolygon(xPoints, yPoints, 3);
            g2D.setPaint(Color.magenta);
            g2D.setFont(new Font("Ink Free", Font.BOLD, 50));
            g2D.drawString("U R A WINNER! :D", 50, 50);    // text, x, y of the baseline
        }
    }
}
