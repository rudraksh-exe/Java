// Syntax cheat sheet 3.7 (Sun 27 Dec 2026): checkboxes, radio buttons, combo boxes, sliders, progress bar, menubars, select a file, color chooser, KeyListener, MouseListener, drag & drop.
// Only syntax shown in the video segments of the day: Bro Code 1:59:36–3:59:29.
// Run: java SyntaxCheatSheet.java 1   (the number picks a section)
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.*;

class SyntaxCheatSheet3_7
{
    public static void main(String[] args)
    {
        int section = args.length > 0 ? Integer.parseInt(args[0]) : 1;
        switch (section)
        {
            case 1:
                new CheckBoxFrame();
                break;
            case 2:
                new RadioFrame();
                break;
            case 3:
                new ComboFrame();
                break;
            case 4:
                new SliderDemo();
                break;
            case 5:
                progressBar();
                break;
            case 6:
                new MenuFrame();
                break;
            case 7:
                new FileFrame();
                break;
            case 8:
                new ColorFrame();
                break;
            case 9:
                new KeyFrame();
                break;
            case 10:
                new MouseFrame();
                break;
            default:
                System.out.println("Pick a section from 1 to 10");
        }
    }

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

    // 1. Check boxes (1:59:36)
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

    // 2. Radio buttons (2:07:58)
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

    // 3. Combo boxes (2:18:16)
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

    // 4. Sliders and ChangeListener (2:28:12)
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

    // 5. Progress bar (2:40:45)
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

    // 6. Menu bar (2:51:23)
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

    // 7. Select a file with JFileChooser (3:06:05)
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

    // 8. Colour chooser (3:15:03)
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

    // 9. KeyListener (3:21:25)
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

    // 10. MouseListener (3:34:01)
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
