import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import javax.swing.*;

public class FXExample extends JFrame {
    private JTextArea textArea;
    private Random random;

    public FXExample() {
        // set up frame
        setTitle("Menu Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        // initialize random for color generation
        random = new Random();
    
        // create area for text
        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 12));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        textArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        textArea.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(textArea);

        // create menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        // First menu item : print date and time 
        JMenuItem item1 = new JMenuItem("Print Date and Time");
        item1.addActionListener(e -> printDateTime());
        
        // Second menu item : write to file
        JMenuItem item2 = new JMenuItem("Write to File");
        item2.addActionListener(e -> writeToFile());

        // Third menu item : change background color
        JMenuItem item3 = new JMenuItem("Random Green Background");
        item3.addActionListener(e -> changeBackgroundColor());

        // Fourth menu item : exit
        JMenuItem item4 = new JMenuItem("Exit");
        item4.addActionListener(e -> System.exit(0));

        // add items to menu
        menu.add(item1);    
        menu.add(item2);
        menu.add(item3);
        menu.addSeparator();
        menu.add(item4);

        // add menu to menu bar
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // add text area to frame

        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }

        // print current date and time to text area
        private void printDateTime() {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = 
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            textArea.append(now.format(formatter) + "\n");
            textArea.setCaretPosition(textArea.getDocument().getLength());
        }

        // Write text area content to a log.txt
        private void writeToFile() {
            try (FileWriter writer = new FileWriter("log.txt")) {
                writer.write(textArea.getText());
                JOptionPane.showMessageDialog(this, "Content written to log.txt");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
        
        // Change background to random green
    private void changeBackgroundColor() {
        int green = 100 + random.nextInt(156);
        textArea.setBackground(new Color(0, green, 0));
    }
        
    public static void main(String[] args) {
        SwingUtilities.invokeLater(FXExample::new);
    }
}




            
