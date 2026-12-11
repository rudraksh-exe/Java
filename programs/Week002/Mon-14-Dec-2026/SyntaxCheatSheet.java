// Syntax cheat sheet: Mon 14 Dec 2026 (Swing part 2: sliders to 2D animation). Run: java SyntaxCheatSheet
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SyntaxCheatSheet
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(SyntaxCheatSheet::build);   // always build Swing on the event thread
    }

    static void build()
    {
        JFrame f = new JFrame("Swing part 2");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel status = new JLabel("Status");

        // 1. Menu bar
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> System.exit(0));
        file.add(open); file.addSeparator(); file.add(exit);
        bar.add(file);
        f.setJMenuBar(bar);

        // 2. File chooser (select a file)
        open.addActionListener(e ->
        {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(f) == JFileChooser.APPROVE_OPTION) status.setText("File: " + fc.getSelectedFile().getName());
        });

        // 3. Slider and progress bar
        JSlider slider = new JSlider(0, 100, 30);
        slider.setMajorTickSpacing(25); slider.setPaintTicks(true); slider.setPaintLabels(true);
        JProgressBar progress = new JProgressBar(0, 100);
        progress.setStringPainted(true);
        slider.addChangeListener(e -> progress.setValue(slider.getValue()));

        // 4. Color chooser
        JButton colorBtn = new JButton("Pick colour");
        colorBtn.addActionListener(e ->
        {
            Color c = JColorChooser.showDialog(f, "Choose", Color.BLUE);
            if (c != null) status.setForeground(c);
        });

        // 5. Drag and drop text into a label
        JTextField dragFrom = new JTextField("drag me", 10);
        dragFrom.setDragEnabled(true);
        JLabel dropHere = new JLabel("drop here");
        dropHere.setTransferHandler(new TransferHandler("text"));   // uses label's setText

        JPanel top = new JPanel(new FlowLayout());
        top.add(slider); top.add(progress); top.add(colorBtn); top.add(dragFrom); top.add(dropHere);

        // 6. 2D graphics + animation + KeyListener + MouseListener + key bindings
        GamePanel game = new GamePanel(status);

        f.add(top, BorderLayout.NORTH);
        f.add(game, BorderLayout.CENTER);
        f.add(status, BorderLayout.SOUTH);
        f.setSize(800, 500);
        f.setVisible(true);
        game.requestFocusInWindow();                          // needed for key events
    }
}

class GamePanel extends JPanel
{
    private int ballX = 50, ballY = 50, dx = 3;
    private int boxX = 300;

    GamePanel(JLabel status)
    {
        setBackground(Color.WHITE);
        setFocusable(true);
        Timer timer = new Timer(16, e -> { ballX += dx; if (ballX < 0 || ballX > getWidth() - 30) dx = -dx; repaint(); });   // animation: ~60 fps
        timer.start();
        addKeyListener(new KeyAdapter()                       // KeyListener (adapter = override only what you need)
        {
            @Override
            public void keyPressed(KeyEvent e)
            {
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) boxX += 10;
                if (e.getKeyCode() == KeyEvent.VK_LEFT) boxX -= 10;
                repaint();
            }
        });
        addMouseListener(new MouseAdapter()                   // MouseListener
        {
            @Override
            public void mouseClicked(MouseEvent e) { status.setText("Clicked at " + e.getX() + ", " + e.getY()); requestFocusInWindow(); }
        });
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("SPACE"), "reverse");   // key binding: works without focus
        getActionMap().put("reverse", new AbstractAction()
        {
            public void actionPerformed(ActionEvent e) { dx = -dx; }
        });
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);                              // clear the old frame
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.RED); g2.fillOval(ballX, ballY, 30, 30);
        g2.setColor(Color.BLUE); g2.fillRect(boxX, 200, 60, 40);
        g2.setColor(Color.BLACK); g2.drawLine(0, 260, getWidth(), 260);
        g2.setStroke(new BasicStroke(3)); g2.drawRect(10, 10, 100, 20);
        g2.drawString("Arrows move box, SPACE reverses ball, click anywhere", 10, 300);
    }
}
