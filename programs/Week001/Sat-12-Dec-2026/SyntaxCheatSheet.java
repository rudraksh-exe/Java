// Syntax cheat sheet: Sat 12 Dec 2026 (semaphores, ForkJoin, JVM, networking, Swing basics).
// Run: java SyntaxCheatSheet      -> console demos.   java SyntaxCheatSheet gui   -> Swing window.
import java.awt.*;
import java.io.*;
import java.lang.reflect.*;
import java.net.*;
import java.util.concurrent.*;
import javax.swing.*;

public class SyntaxCheatSheet
{
    public static void main(String[] args) throws Exception
    {
        if (args.length > 0 && args[0].equals("gui")) { SwingUtilities.invokeLater(SyntaxCheatSheet::swingBasics); return; }
        semaphoreAndMutex();
        forkJoin();
        jvm();
        networking();
    }

    // 1. Semaphore (N permits) and mutex (1 permit)
    static void semaphoreAndMutex() throws InterruptedException
    {
        Semaphore parking = new Semaphore(2);                 // only 2 threads inside at once
        Semaphore mutex = new Semaphore(1);                   // binary semaphore = mutex
        Runnable car = () ->
        {
            try
            {
                parking.acquire();                            // take a permit or wait
                System.out.println(Thread.currentThread().getName() + " parked");
                Thread.sleep(50);
            }
            catch (InterruptedException e) { }
            finally { parking.release(); }                    // give the permit back
        };
        Thread[] ts = new Thread[4];
        for (int i = 0; i < 4; i++) { ts[i] = new Thread(car, "car" + i); ts[i].start(); }
        for (Thread t : ts) t.join();
        mutex.acquire(); System.out.println("inside mutex"); mutex.release();
    }

    // 2. ForkJoinPool with RecursiveTask (split work, join results)
    static void forkJoin()
    {
        long[] nums = new long[1_000];
        for (int i = 0; i < nums.length; i++) nums[i] = i + 1;
        long sum = ForkJoinPool.commonPool().invoke(new SumTask(nums, 0, nums.length));
        System.out.println("fork-join sum=" + sum);
    }

    // 3. JVM: bytecode, class loading, reflection, memory and GC
    static void jvm() throws Exception
    {
        // javac makes .class bytecode; see it with: javap -c SyntaxCheatSheet
        System.out.println("loaded by " + SyntaxCheatSheet.class.getClassLoader() + ", String by " + String.class.getClassLoader());   // null = bootstrap loader
        Class<?> c = Class.forName("Person");                 // reflection: inspect class at runtime
        for (Field f : c.getDeclaredFields()) System.out.println("field: " + f.getName());
        Object p = c.getDeclaredConstructor(String.class).newInstance("Asha");
        Method m = c.getDeclaredMethod("greet");
        m.invoke(p);
        Runtime rt = Runtime.getRuntime();
        System.out.println("heap used MB=" + (rt.totalMemory() - rt.freeMemory()) / 1_000_000 + " max MB=" + rt.maxMemory() / 1_000_000);
        System.gc();                                          // only a request; JVM decides
        // JIT compiles hot methods to machine code; monitor with: jps, jcmd <pid> GC.heap_info, jconsole
    }

    // 4. Networking: InetAddress, URL, TCP sockets, UDP datagrams
    static void networking() throws Exception
    {
        InetAddress local = InetAddress.getLoopbackAddress();
        System.out.println("host=" + local.getHostName() + " ip=" + local.getHostAddress());
        URL url = URI.create("https://example.com:443/docs/index.html?q=java").toURL();
        System.out.println(url.getProtocol() + " " + url.getHost() + " " + url.getPort() + " " + url.getPath() + " " + url.getQuery());
        try (ServerSocket server = new ServerSocket(0))       // TCP server on any free port
        {
            int port = server.getLocalPort();
            Thread srv = new Thread(() ->
            {
                try (Socket s = server.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                     PrintWriter out = new PrintWriter(s.getOutputStream(), true))
                {
                    out.println("Echo: " + in.readLine());
                }
                catch (IOException e) { }
            });
            srv.start();
            try (Socket client = new Socket("localhost", port);
                 PrintWriter out = new PrintWriter(client.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream())))
            {
                out.println("hello TCP");
                System.out.println(in.readLine());
            }
            srv.join();
        }
        try (DatagramSocket receiver = new DatagramSocket(0); DatagramSocket sender = new DatagramSocket())   // UDP: no connection
        {
            byte[] data = "hello UDP".getBytes();
            sender.send(new DatagramPacket(data, data.length, InetAddress.getLoopbackAddress(), receiver.getLocalPort()));
            DatagramPacket pkt = new DatagramPacket(new byte[100], 100);
            receiver.receive(pkt);
            System.out.println("UDP got: " + new String(pkt.getData(), 0, pkt.getLength()));
        }
    }

    // 5. Swing: frame, label, panel, button, layouts, layered pane, new window, dialogs, text field, check box, radio, combo
    static void swingBasics()
    {
        JFrame f = new JFrame("Swing basics");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());                      // NORTH, SOUTH, EAST, WEST, CENTER
        JLabel status = new JLabel("Status", SwingConstants.CENTER);
        JPanel form = new JPanel(new FlowLayout());           // left to right, wraps
        JTextField name = new JTextField(10);
        JCheckBox agree = new JCheckBox("I agree");
        JRadioButton male = new JRadioButton("Male"), female = new JRadioButton("Female");
        ButtonGroup g = new ButtonGroup(); g.add(male); g.add(female);   // only one radio selected
        JComboBox<String> city = new JComboBox<>(new String[]{"Thane", "Mumbai", "Pune"});
        JButton submit = new JButton("Submit");
        submit.addActionListener(e -> status.setText(name.getText() + ", " + city.getSelectedItem() + ", agree=" + agree.isSelected()));
        form.add(new JLabel("Name")); form.add(name); form.add(agree); form.add(male); form.add(female); form.add(city); form.add(submit);
        JPanel grid = new JPanel(new GridLayout(2, 2));        // rows, cols
        for (int i = 1; i <= 4; i++) grid.add(new JButton("Btn " + i));
        JButton dialog = new JButton("Dialog");
        dialog.addActionListener(e -> JOptionPane.showMessageDialog(f, "Hello from JOptionPane"));
        JButton newWin = new JButton("New window");
        newWin.addActionListener(e -> { JFrame w = new JFrame("Second"); w.setSize(200, 100); w.setVisible(true); });
        JLayeredPane layers = new JLayeredPane();
        layers.setPreferredSize(new Dimension(150, 60));
        JLabel back = new JLabel("back"); back.setOpaque(true); back.setBackground(Color.PINK); back.setBounds(0, 0, 100, 50);
        JLabel front = new JLabel("front"); front.setOpaque(true); front.setBackground(Color.CYAN); front.setBounds(40, 15, 100, 40);
        layers.add(back, Integer.valueOf(0)); layers.add(front, Integer.valueOf(1));   // higher number draws on top
        JPanel east = new JPanel(new GridLayout(3, 1)); east.add(dialog); east.add(newWin); east.add(layers);
        f.add(form, BorderLayout.NORTH); f.add(grid, BorderLayout.CENTER); f.add(east, BorderLayout.EAST); f.add(status, BorderLayout.SOUTH);
        f.setSize(700, 300);
        f.setVisible(true);
    }
}

class SumTask extends RecursiveTask<Long>
{
    private final long[] a; private final int lo, hi;
    SumTask(long[] a, int lo, int hi) { this.a = a; this.lo = lo; this.hi = hi; }

    protected Long compute()
    {
        if (hi - lo <= 100) { long s = 0; for (int i = lo; i < hi; i++) s += a[i]; return s; }   // small: do it directly
        int mid = (lo + hi) / 2;
        SumTask left = new SumTask(a, lo, mid);
        left.fork();                                          // run left half in another thread
        return new SumTask(a, mid, hi).compute() + left.join();
    }
}

class Person
{
    private final String name;
    public Person(String name) { this.name = name; }
    public void greet() { System.out.println("Hi, I am " + name); }
}
