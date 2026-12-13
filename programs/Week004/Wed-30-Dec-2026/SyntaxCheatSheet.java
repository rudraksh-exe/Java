// Syntax cheat sheet 4.3 (Wed 30 Dec 2026): key bindings, 2D graphics, 2D animations, How to Create Database, How to Connect to Databases, A Very Dangerous Command, How To Create Tables, Creating Tables Without Constraints, Creating Tables with Constraints, Insert Into, Insert Into Example, Generate 1000 Rows with Mockaroo.
// Only syntax shown in the video segments of the day: Bro Code 3:59:29–4:48:33; freeCodeCamp 0:30:15–1:12:28.
// Run: java SyntaxCheatSheet.java 1   (the number picks a section)
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class SyntaxCheatSheet4_3
{
    public static void main(String[] args)
    {
        int section = args.length > 0 ? Integer.parseInt(args[0]) : 1;
        if (section == 1)
        {
            new Game();
            return;
        }
        JFrame frame = new JFrame("2D graphics");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new MyPanel());
        frame.pack();
        frame.setLocationRelativeTo(null);                 // opens in the centre of the screen
        frame.setVisible(true);
    }


    // 1. Key bindings: InputMap, ActionMap, AbstractAction (3:59:29)
    static class Game
    {
        JFrame frame = new JFrame("KeyBinding Demo");
        JLabel label = new JLabel();
        Action upAction = new UpAction();
        Action downAction = new DownAction();
        Action leftAction = new LeftAction();
        Action rightAction = new RightAction();

        Game()
        {
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(420, 420);
            frame.setLayout(null);
            label.setBackground(Color.red);
            label.setBounds(100, 100, 100, 100);
            label.setOpaque(true);
            label.getInputMap().put(KeyStroke.getKeyStroke("UP"), "upAction");   // key -> action name
            label.getActionMap().put("upAction", upAction);                      // action name -> code to run
            label.getInputMap().put(KeyStroke.getKeyStroke("DOWN"), "downAction");
            label.getActionMap().put("downAction", downAction);
            label.getInputMap().put(KeyStroke.getKeyStroke('a'), "leftAction");  // a character key
            label.getActionMap().put("leftAction", leftAction);
            label.getInputMap().put(KeyStroke.getKeyStroke('d'), "rightAction");
            label.getActionMap().put("rightAction", rightAction);
            frame.add(label);
            frame.setVisible(true);
        }

        class UpAction extends AbstractAction
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                label.setLocation(label.getX(), label.getY() - 10);
            }
        }

        class DownAction extends AbstractAction
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                label.setLocation(label.getX(), label.getY() + 10);
            }
        }

        class LeftAction extends AbstractAction
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                label.setLocation(label.getX() - 10, label.getY());
            }
        }

        class RightAction extends AbstractAction
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                label.setLocation(label.getX() + 10, label.getY());
            }
        }
    }

    // 2. 2D graphics: paint, Graphics2D, shapes, text, image (4:11:38)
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
