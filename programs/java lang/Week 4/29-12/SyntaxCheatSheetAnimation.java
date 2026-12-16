// Syntax cheat sheet 4.2 (Tue 29 Dec 2026): 2D graphics, 2D animations, How to Create Database, How to Connect to Databases, A Very Dangerous Command, How To Create Tables, Creating Tables Without Constraints, Creating Tables with Constraints.
// Only syntax shown in the video segments of the day: Bro Code: Java Swing GUI Full Course ☕ from 4:11:38 to 4:48:33; freeCodeCamp: Learn PostgreSQL Tutorial - Full Course for Beginners from 0:30:15 to 0:55:55.
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class SyntaxCheatSheet4_2Animation
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("2D animation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new MyPanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // 1. 2D animation: Timer, ActionListener, repaint (4:31:15)
    static class MyPanel extends JPanel implements ActionListener
    {
        final int PANEL_WIDTH = 500;
        final int PANEL_HEIGHT = 500;
        Image enemy = new ImageIcon("image.png").getImage();   // image file in the folder you run from
        Timer timer;
        int xVelocity = 1;
        int yVelocity = 1;
        int x = 0;
        int y = 0;

        MyPanel()
        {
            this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
            this.setBackground(Color.black);
            timer = new Timer(10, this);                   // calls actionPerformed() every 10 ms
            timer.start();
        }

        public void paint(Graphics g)
        {
            super.paint(g);                                // paints the background first
            Graphics2D g2D = (Graphics2D) g;
            g2D.drawImage(enemy, x, y, null);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (x >= PANEL_WIDTH - enemy.getWidth(null) || x < 0)
                xVelocity = xVelocity * -1;                // hit a side: reverse direction
            x = x + xVelocity;
            if (y >= PANEL_HEIGHT - enemy.getHeight(null) || y < 0)
                yVelocity = yVelocity * -1;
            y = y + yVelocity;
            repaint();                                     // calls paint() again with the new x, y
        }
    }
}
