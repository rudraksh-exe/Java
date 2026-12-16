// Syntax cheat sheet 4.1 (Mon 28 Dec 2026): color chooser, KeyListener, MouseListener, drag & drop, key bindings.
// Only syntax shown in the video segments of the day: Bro Code: Java Swing GUI Full Course ☕ from 3:15:03 till 4:11:38.
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class SyntaxCheatSheet4_1DragDrop
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Drag and drop");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new DragPanel());
        frame.setSize(600, 600);
        frame.setLocationRelativeTo(null);                 // opens in the centre of the screen
        frame.setVisible(true);
    }


    // 1. Drag and drop: MouseAdapter, MouseMotionAdapter, Point, paintComponent (3:45:12)
    static class DragPanel extends JPanel
    {
        ImageIcon image = new ImageIcon("image.png");      // image file in the folder you run from
        Point imageCorner;
        Point prevPt;

        DragPanel()
        {
            imageCorner = new Point(0, 0);
            ClickListener clickListener = new ClickListener();
            DragListener dragListener = new DragListener();
            this.addMouseListener(clickListener);
            this.addMouseMotionListener(dragListener);
        }

        public void paintComponent(Graphics g)
        {
            super.paintComponent(g);                       // clears the old frame first
            image.paintIcon(this, g, (int) imageCorner.getX(), (int) imageCorner.getY());
        }

        private class ClickListener extends MouseAdapter   // adapter: override only the methods you need
        {
            public void mousePressed(MouseEvent e)
            {
                prevPt = e.getPoint();
            }
        }

        private class DragListener extends MouseMotionAdapter
        {
            public void mouseDragged(MouseEvent e)
            {
                Point currentPt = e.getPoint();
                imageCorner.translate((int) (currentPt.getX() - prevPt.getX()), (int) (currentPt.getY() - prevPt.getY()));   // move by the drag distance
                prevPt = currentPt;
                repaint();                                 // calls paintComponent() again
            }
        }
    }
}
