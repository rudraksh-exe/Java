// Syntax cheat sheet 4.1 (Mon 28 Dec 2026): color chooser, KeyListener, MouseListener, drag & drop, key bindings.
// Only syntax shown in the video segments of the day: Bro Code: Java Swing GUI Full Course ☕ from 3:15:03 till 4:11:38.
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class SyntaxCheatSheet4_1Swing2
{
    public static void main(String[] args)
    {
        new Game();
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
}
