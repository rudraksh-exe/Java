// Syntax cheat sheet 2.2 (Tue 15 Dec 2026): Java Swing GUI from frames to MouseListener.
// Only syntax shown in the Bro Code Swing course up to 3:45:12. Run: java SyntaxCheatSheet.java 4   (the number picks a section)
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.*;

class SyntaxCheatSheet2_2
{
    public static void main(String[] args)
    {
        int section = args.length > 0 ? Integer.parseInt(args[0]) : 1;
        switch (section)
        {
            case 1:
                frames();
                break;
            case 2:
                labels();
                break;
            case 3:
                panels();
                break;
            case 4:
                new ButtonFrame();
                break;
            case 5:
                borderLayout();
                break;
            case 6:
                flowLayout();
                break;
            case 7:
                gridLayout();
                break;
            case 8:
                layeredPane();
                break;
            case 9:
                new LaunchPage();
                break;
            case 10:
                optionPane();
                break;
            case 11:
                new TextFieldFrame();
                break;
            case 12:
                new CheckBoxFrame();
                break;
            case 13:
                new RadioFrame();
                break;
            case 14:
                new ComboFrame();
                break;
            case 15:
                new SliderDemo();
                break;
            case 16:
                progressBar();
                break;
            case 17:
                new MenuFrame();
                break;
            case 18:
                new FileFrame();
                break;
            case 19:
                new ColorFrame();
                break;
            case 20:
                new KeyFrame();
                break;
            case 21:
                new MouseFrame();
                break;
            default:
                System.out.println("Pick a section from 1 to 21");
        }
    }

    // 1. Frames (0:00:00)
    static void frames()
    {
        JFrame frame = new JFrame();                       // a window
        frame.setTitle("JFrame title goes here");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // close button ends the program
        frame.setResizable(false);
        frame.setSize(420, 420);                           // width, height in pixels
        ImageIcon image = new ImageIcon("image.png");      // image file in the folder you run from
        frame.setIconImage(image.getImage());
        frame.getContentPane().setBackground(new Color(0x123456));   // hex colour, or new Color(r, g, b)
        frame.setVisible(true);
    }

    // 2. Labels (0:12:09)
    static void labels()
    {
        ImageIcon image = new ImageIcon("image.png");
        Border border = BorderFactory.createLineBorder(Color.green, 3);
        JLabel label = new JLabel();
        label.setText("bro, do you even code?");
        label.setIcon(image);
        label.setHorizontalTextPosition(JLabel.CENTER);    // text LEFT, CENTER or RIGHT of the image
        label.setVerticalTextPosition(JLabel.TOP);         // text TOP, CENTER or BOTTOM of the image
        label.setForeground(new Color(0x00FF00));          // text colour
        label.setFont(new Font("MV Boli", Font.PLAIN, 20));
        label.setIconTextGap(-25);                         // gap between text and image
        label.setBackground(Color.black);
        label.setOpaque(true);                             // needed to show the background colour
        label.setBorder(border);
        label.setVerticalAlignment(JLabel.CENTER);         // place of image + text inside the label
        label.setHorizontalAlignment(JLabel.CENTER);
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(label);
        frame.pack();                                      // frame size fits its components
        frame.setVisible(true);
        // with frame.setLayout(null) place it yourself: label.setBounds(100, 100, 250, 250);
    }

    // 3. Panels (0:29:35)
    static void panels()
    {
        JLabel label = new JLabel("Hi");
        label.setBounds(100, 100, 75, 75);                 // x, y, width, height inside the panel
        JPanel redPanel = new JPanel();
        redPanel.setBackground(Color.red);
        redPanel.setBounds(0, 0, 250, 250);
        redPanel.setLayout(null);
        redPanel.add(label);
        JPanel bluePanel = new JPanel();
        bluePanel.setBackground(Color.blue);
        bluePanel.setBounds(250, 0, 250, 250);
        JPanel greenPanel = new JPanel();
        greenPanel.setBackground(Color.green);
        greenPanel.setBounds(0, 250, 500, 250);
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);                             // no layout manager, so setBounds decides
        frame.setSize(750, 750);
        frame.add(redPanel);
        frame.add(bluePanel);
        frame.add(greenPanel);
        frame.setVisible(true);
    }

    // 4. Buttons and ActionListener (0:42:27)
    static class ButtonFrame extends JFrame implements ActionListener
    {
        JButton button;
        JLabel label;

        ButtonFrame()
        {
            label = new JLabel("You clicked!");
            label.setBounds(150, 250, 150, 50);
            label.setVisible(false);
            button = new JButton();
            button.setBounds(100, 100, 250, 100);
            button.addActionListener(this);                // this object handles the click
            // short form: button.addActionListener(e -> System.out.println("clicked"));
            button.setText("I'm a button!");
            button.setFocusable(false);                    // no focus box around the text
            button.setIcon(new ImageIcon("image.png"));
            button.setHorizontalTextPosition(JButton.CENTER);
            button.setVerticalTextPosition(JButton.BOTTOM);
            button.setFont(new Font("Comic Sans", Font.BOLD, 25));
            button.setIconTextGap(-15);
            button.setForeground(Color.cyan);
            button.setBackground(Color.lightGray);
            button.setBorder(BorderFactory.createEtchedBorder());
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setLayout(null);
            this.setSize(500, 500);
            this.add(button);
            this.add(label);
            this.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (e.getSource() == button)                   // which component was clicked
            {
                button.setEnabled(false);
                label.setVisible(true);
            }
        }
    }

    // 5. BorderLayout (0:56:19)
    static JPanel colouredPanel(Color color)
    {
        JPanel panel = new JPanel();
        panel.setBackground(color);
        panel.setPreferredSize(new Dimension(100, 100));   // layout managers use this, not setBounds
        return panel;
    }

    static void borderLayout()
    {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new BorderLayout(10, 10));         // gaps between the 5 areas
        frame.add(colouredPanel(Color.red), BorderLayout.NORTH);
        frame.add(colouredPanel(Color.green), BorderLayout.WEST);
        frame.add(colouredPanel(Color.yellow), BorderLayout.EAST);
        frame.add(colouredPanel(Color.magenta), BorderLayout.SOUTH);
        frame.add(colouredPanel(Color.blue), BorderLayout.CENTER);   // centre takes the space left
        frame.setVisible(true);
    }

    // 6. FlowLayout (1:07:25)
    static void flowLayout()
    {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));   // left to right, wraps to the next row
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(250, 250));
        panel.setBackground(Color.lightGray);
        panel.setLayout(new FlowLayout());
        for (int i = 1; i <= 9; i++)
            panel.add(new JButton("" + i));
        frame.add(panel);
        frame.setVisible(true);
    }

    // 7. GridLayout (1:14:53)
    static void gridLayout()
    {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new GridLayout(3, 3, 10, 10));     // rows, columns, gaps; every cell the same size
        for (int i = 1; i <= 9; i++)
            frame.add(new JButton("" + i));
        frame.setVisible(true);
    }

    // 8. JLayeredPane (1:19:45)
    static JLabel colouredLabel(Color color, int position)
    {
        JLabel label = new JLabel();
        label.setOpaque(true);
        label.setBackground(color);
        label.setBounds(position, position, 200, 200);
        return label;
    }

    static void layeredPane()
    {
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 500, 500);
        layeredPane.add(colouredLabel(Color.red, 50), Integer.valueOf(0));    // higher layer number is drawn on top
        layeredPane.add(colouredLabel(Color.green, 100), Integer.valueOf(2));
        layeredPane.add(colouredLabel(Color.blue, 150), Integer.valueOf(1));
        // named layers also work: JLayeredPane.DEFAULT_LAYER, PALETTE_LAYER, DRAG_LAYER
        JFrame frame = new JFrame("JLayeredPane");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(new Dimension(500, 500));
        frame.setLayout(null);
        frame.add(layeredPane);
        frame.setVisible(true);
    }

    // 9. Open a new window (1:27:54)
    static class LaunchPage implements ActionListener
    {
        JFrame frame = new JFrame();
        JButton myButton = new JButton("New Window");

        LaunchPage()
        {
            myButton.setBounds(100, 160, 200, 40);
            myButton.setFocusable(false);
            myButton.addActionListener(this);
            frame.add(myButton);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(420, 420);
            frame.setLayout(null);
            frame.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (e.getSource() == myButton)
            {
                frame.dispose();                           // closes only this window
                NewWindow myWindow = new NewWindow();
            }
        }
    }

    static class NewWindow
    {
        JFrame frame = new JFrame();
        JLabel label = new JLabel("Hello!");

        NewWindow()
        {
            label.setBounds(0, 0, 100, 50);
            label.setFont(new Font(null, Font.PLAIN, 25));
            frame.add(label);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(420, 420);
            frame.setLayout(null);
            frame.setVisible(true);
        }
    }

    // 10. JOptionPane dialogs (1:38:12)
    static void optionPane()
    {
        JOptionPane.showMessageDialog(null, "This is some useless info", "title", JOptionPane.INFORMATION_MESSAGE);   // also PLAIN, QUESTION, WARNING, ERROR
        int answer = JOptionPane.showConfirmDialog(null, "bro, do you even code?", "title", JOptionPane.YES_NO_CANCEL_OPTION);   // 0 yes, 1 no, 2 cancel
        String name = JOptionPane.showInputDialog("What is your name?");
        String[] responses = {"No, you're awesome!", "thank you!", "*blush*"};
        int choice = JOptionPane.showOptionDialog(null, "You are awesome!", "secret message", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE, null, responses, responses[0]);
        System.out.println(answer + " " + name + " " + choice);
    }

    // 11. Text fields (1:50:03)
    static class TextFieldFrame extends JFrame implements ActionListener
    {
        JButton button = new JButton("Submit");
        JTextField textField = new JTextField();

        TextFieldFrame()
        {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setLayout(new FlowLayout());
            button.addActionListener(this);
            textField.setPreferredSize(new Dimension(250, 40));
            textField.setFont(new Font("Consolas", Font.PLAIN, 35));
            textField.setForeground(new Color(0x00FF00));
            textField.setBackground(Color.black);
            textField.setCaretColor(Color.white);          // the blinking cursor
            textField.setText("username");
            this.add(button);
            this.add(textField);
            this.pack();
            this.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (e.getSource() == button)
            {
                System.out.println("Welcome " + textField.getText());
                button.setEnabled(false);
                textField.setEditable(false);
            }
        }
    }

    // 12. Check boxes (1:59:36)
    static class CheckBoxFrame extends JFrame implements ActionListener
    {
        JButton button = new JButton("Submit");
        JCheckBox checkBox = new JCheckBox();

        CheckBoxFrame()
        {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setLayout(new FlowLayout());
            button.addActionListener(this);
            checkBox.setText("I'm not a robot");
            checkBox.setFocusable(false);
            checkBox.setFont(new Font("Consolas", Font.PLAIN, 35));
            // checkBox.setIcon(xIcon); checkBox.setSelectedIcon(checkIcon);   images for unticked and ticked
            this.add(button);
            this.add(checkBox);
            this.pack();
            this.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (e.getSource() == button)
                System.out.println(checkBox.isSelected());   // true when ticked
        }
    }

    // 13. Radio buttons (2:07:58)
    static class RadioFrame extends JFrame implements ActionListener
    {
        JRadioButton pizzaButton = new JRadioButton("pizza");
        JRadioButton burgerButton = new JRadioButton("hamburger");
        JRadioButton hotdogButton = new JRadioButton("hotdog");

        RadioFrame()
        {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setLayout(new FlowLayout());
            ButtonGroup group = new ButtonGroup();         // only one button of a group stays selected
            group.add(pizzaButton);
            group.add(burgerButton);
            group.add(hotdogButton);
            pizzaButton.addActionListener(this);
            burgerButton.addActionListener(this);
            hotdogButton.addActionListener(this);
            this.add(pizzaButton);
            this.add(burgerButton);
            this.add(hotdogButton);
            this.pack();
            this.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (e.getSource() == pizzaButton)
                System.out.println("You ordered pizza!");
            else if (e.getSource() == burgerButton)
                System.out.println("You ordered a hamburger!");
            else if (e.getSource() == hotdogButton)
                System.out.println("You ordered a hotdog!");
        }
    }

    // 14. Combo boxes (2:18:16)
    static class ComboFrame extends JFrame implements ActionListener
    {
        String[] animals = {"dog", "cat", "bird"};
        JComboBox<String> comboBox = new JComboBox<String>(animals);

        ComboFrame()
        {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setLayout(new FlowLayout());
            comboBox.addItem("horse");                     // adds at the end
            comboBox.insertItemAt("pig", 0);
            comboBox.setSelectedIndex(0);
            comboBox.removeItem("cat");
            // also: setEditable(true), getItemCount(), removeItemAt(0), removeAllItems()
            comboBox.addActionListener(this);
            this.add(comboBox);
            this.pack();
            this.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (e.getSource() == comboBox)
                System.out.println(comboBox.getSelectedItem() + " at index " + comboBox.getSelectedIndex());
        }
    }

    // 15. Sliders and ChangeListener (2:28:12)
    static class SliderDemo implements ChangeListener
    {
        JFrame frame = new JFrame("Slider Demo");
        JPanel panel = new JPanel();
        JLabel label = new JLabel();
        JSlider slider = new JSlider(0, 100, 50);          // min, max, starting value

        SliderDemo()
        {
            slider.setPreferredSize(new Dimension(400, 200));
            slider.setPaintTicks(true);
            slider.setMinorTickSpacing(10);
            slider.setPaintTrack(true);
            slider.setMajorTickSpacing(25);
            slider.setPaintLabels(true);                   // numbers at the major ticks
            slider.setOrientation(SwingConstants.VERTICAL);
            slider.addChangeListener(this);
            label.setFont(new Font("MV Boli", Font.PLAIN, 25));
            label.setText("°C = " + slider.getValue());
            panel.add(slider);
            panel.add(label);
            frame.add(panel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(420, 420);
            frame.setVisible(true);
        }

        @Override
        public void stateChanged(ChangeEvent e)
        {
            label.setText("°C = " + slider.getValue());    // runs every time the slider moves
        }
    }

    // 16. Progress bar (2:40:45)
    static void progressBar()
    {
        JProgressBar bar = new JProgressBar(0, 100);       // min, max
        bar.setValue(0);
        bar.setBounds(0, 0, 420, 50);
        bar.setStringPainted(true);                        // shows the percentage
        bar.setFont(new Font("MV Boli", Font.BOLD, 25));
        bar.setForeground(Color.red);
        bar.setBackground(Color.black);
        JFrame frame = new JFrame();
        frame.add(bar);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 420);
        frame.setLayout(null);
        frame.setVisible(true);
        int counter = 0;
        while (counter <= 100)
        {
            bar.setValue(counter);
            try
            {
                Thread.sleep(50);
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
            counter += 1;
        }
        bar.setString("Done! :)");                         // replaces the percentage text
    }

    // 17. Menu bar (2:51:23)
    static class MenuFrame extends JFrame implements ActionListener
    {
        JMenuItem loadItem = new JMenuItem("Load");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        MenuFrame()
        {
            JMenuBar menuBar = new JMenuBar();
            JMenu fileMenu = new JMenu("File");
            JMenu editMenu = new JMenu("Edit");
            loadItem.addActionListener(this);
            saveItem.addActionListener(this);
            exitItem.addActionListener(this);
            fileMenu.setMnemonic(KeyEvent.VK_F);           // Alt + F opens File
            loadItem.setMnemonic(KeyEvent.VK_L);           // then L picks Load
            fileMenu.add(loadItem);
            fileMenu.add(saveItem);
            fileMenu.add(exitItem);
            menuBar.add(fileMenu);
            menuBar.add(editMenu);
            this.setJMenuBar(menuBar);
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setSize(500, 500);
            this.setLayout(new FlowLayout());
            this.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (e.getSource() == loadItem)
                System.out.println("*beep boop* you loaded a file");
            else if (e.getSource() == saveItem)
                System.out.println("*beep boop* you saved a file");
            else if (e.getSource() == exitItem)
                System.exit(0);                            // ends the program
        }
    }

    // 18. Select a file with JFileChooser (3:06:05)
    static class FileFrame extends JFrame implements ActionListener
    {
        JButton button = new JButton("Select File");

        FileFrame()
        {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setLayout(new FlowLayout());
            button.addActionListener(this);
            this.add(button);
            this.pack();
            this.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (e.getSource() == button)
            {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setCurrentDirectory(new File("."));   // start in the current folder
                int response = fileChooser.showOpenDialog(null);  // or showSaveDialog(null)
                if (response == JFileChooser.APPROVE_OPTION)      // user clicked Open
                {
                    File file = new File(fileChooser.getSelectedFile().getAbsolutePath());
                    System.out.println(file);
                }
            }
        }
    }

    // 19. Colour chooser (3:15:03)
    static class ColorFrame extends JFrame implements ActionListener
    {
        JButton button = new JButton("Pick a color");
        JLabel label = new JLabel("This is some text :D");

        ColorFrame()
        {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setLayout(new FlowLayout());
            button.addActionListener(this);
            label.setBackground(Color.white);
            label.setFont(new Font("MV Boli", Font.PLAIN, 40));
            label.setOpaque(true);
            this.add(button);
            this.add(label);
            this.pack();
            this.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e)
        {
            if (e.getSource() == button)
            {
                Color color = JColorChooser.showDialog(null, "Pick a color", Color.black);   // returns the picked colour
                label.setForeground(color);
            }
        }
    }

    // 20. KeyListener (3:21:25)
    static class KeyFrame extends JFrame implements KeyListener
    {
        JLabel label = new JLabel();

        KeyFrame()
        {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setSize(500, 500);
            this.setLayout(null);
            this.addKeyListener(this);
            label.setBounds(0, 0, 100, 100);
            label.setBackground(Color.red);
            label.setOpaque(true);
            this.getContentPane().setBackground(Color.black);
            this.add(label);
            this.setVisible(true);
        }

        @Override
        public void keyTyped(KeyEvent e)                   // a character was typed: getKeyChar()
        {
            switch (e.getKeyChar())
            {
                case 'a':
                    label.setLocation(label.getX() - 10, label.getY());
                    break;
                case 'w':
                    label.setLocation(label.getX(), label.getY() - 10);
                    break;
                case 's':
                    label.setLocation(label.getX(), label.getY() + 10);
                    break;
                case 'd':
                    label.setLocation(label.getX() + 10, label.getY());
                    break;
            }
        }

        @Override
        public void keyPressed(KeyEvent e)                 // any key pressed down: getKeyCode()
        {
            switch (e.getKeyCode())
            {
                case 37:                                   // left arrow
                    label.setLocation(label.getX() - 10, label.getY());
                    break;
                case 38:                                   // up arrow
                    label.setLocation(label.getX(), label.getY() - 10);
                    break;
                case 39:                                   // right arrow
                    label.setLocation(label.getX() + 10, label.getY());
                    break;
                case 40:                                   // down arrow
                    label.setLocation(label.getX(), label.getY() + 10);
                    break;
            }
        }

        @Override
        public void keyReleased(KeyEvent e)
        {
            System.out.println("Released key char: " + e.getKeyChar() + ", key code: " + e.getKeyCode());
        }
    }

    // 21. MouseListener (3:34:01)
    static class MouseFrame extends JFrame implements MouseListener
    {
        JLabel label = new JLabel();

        MouseFrame()
        {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setSize(500, 500);
            this.setLayout(null);
            label.setBounds(0, 0, 100, 100);
            label.setBackground(Color.red);
            label.setOpaque(true);
            label.addMouseListener(this);
            this.add(label);
            this.setVisible(true);
        }

        @Override
        public void mouseClicked(MouseEvent e)             // pressed and released on the component
        {
            System.out.println("You clicked the mouse");
        }

        @Override
        public void mousePressed(MouseEvent e)
        {
            label.setBackground(Color.yellow);
        }

        @Override
        public void mouseReleased(MouseEvent e)
        {
            label.setBackground(Color.green);
        }

        @Override
        public void mouseEntered(MouseEvent e)             // pointer moved onto the component
        {
            label.setBackground(Color.blue);
        }

        @Override
        public void mouseExited(MouseEvent e)
        {
            label.setBackground(Color.red);
        }
    }
}
