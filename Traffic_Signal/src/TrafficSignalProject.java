import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TrafficSignalProject extends JFrame {

    // Signal Panels
    private JPanel redSignalPanel, yellowSignalPanel, greenSignalPanel;
    // Car Panel
    private JPanel carPanel;
    // Buttons
    private JButton startButton, slowButton, stopButton, reverseButton;
    // Timer for car movement
    private Timer carMoveTimer;
    private int carSpeed = 1; // Speed of car (initially slow)
    private int carXPosition = 10; // Initial position of the car
    private int direction = 1; // 1 for forward, -1 for reverse

    public TrafficSignalProject() {
        setSize(600, 400);
        setTitle("Traffic Signal Project");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(300, 200);
        setLayout(null);

        ImageIcon back = new ImageIcon(getClass().getResource("images/back (1).png"));
        JLabel imageLabel = new JLabel(back);
        imageLabel.setBounds(0, 0, getWidth(), getHeight());
        add(imageLabel);

        // Red Signal Panel
        redSignalPanel = new JPanel();
        redSignalPanel.setBounds(374, 40, 40, 40);
        redSignalPanel.setBackground(Color.BLACK);  // Initially black
        imageLabel.add(redSignalPanel);

        // Yellow Signal Panel
        yellowSignalPanel = new JPanel();
        yellowSignalPanel.setBounds(424, 40, 40, 40);
        yellowSignalPanel.setBackground(Color.BLACK);  // Initially black
        imageLabel.add(yellowSignalPanel);

        // Green Signal Panel
        greenSignalPanel = new JPanel();
        greenSignalPanel.setBounds(474, 40, 40, 40);
        greenSignalPanel.setBackground(Color.BLACK);  // Initially black
        imageLabel.add(greenSignalPanel);

        // Car Panel
        carPanel = new JPanel();
        carPanel.setBounds(10, 310, 80, 40);
        carPanel.setBackground(new Color(115, 115, 115));
        imageLabel.add(carPanel);

        ImageIcon car = new ImageIcon(getClass().getResource("images/car.png"));
        JLabel carLabel = new JLabel(car);
        carLabel.setBounds(0, 0, 80, 40);
        carPanel.add(carLabel);

        // Buttons
        startButton = new JButton("Start");
        startButton.setBounds(10, 10, 80, 30);
        startButton.setForeground(new Color(255, 255, 255));
        startButton.setBackground(new Color(0, 133, 11));
        startButton.setFont(new Font("Railway",Font.BOLD,18));
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                greenSignalPanel.setBackground(Color.GREEN);
                yellowSignalPanel.setBackground(Color.BLACK);
                redSignalPanel.setBackground(Color.BLACK);
                carSpeed = 2;  // Fast speed
                direction = 1; // Move forward
                startCarMovement();
            }
        });
        imageLabel.add(startButton);

        slowButton = new JButton("Slow");
        slowButton.setBounds(10, 50, 80, 30);
        slowButton.setForeground(new Color(255, 255, 255));
        slowButton.setBackground(new Color(246, 149, 3));
        slowButton.setFont(new Font("Railway",Font.BOLD,18));
        slowButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                greenSignalPanel.setBackground(Color.BLACK);
                yellowSignalPanel.setBackground(Color.YELLOW);
                redSignalPanel.setBackground(Color.BLACK);
                carSpeed = 1;  // Slow speed
                direction = 1; // Move forward
                startCarMovement();
            }
        });
        imageLabel.add(slowButton);

        stopButton = new JButton("Stop");
        stopButton.setBounds(10, 90, 80, 30);
        stopButton.setForeground(new Color(255, 255, 255));
        stopButton.setBackground(new Color(246, 3, 60));
        stopButton.setFont(new Font("Railway",Font.BOLD,18));
        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                greenSignalPanel.setBackground(Color.BLACK);
                yellowSignalPanel.setBackground(Color.BLACK);
                redSignalPanel.setBackground(Color.RED);
                carSpeed = 0;  // Stop car
                direction = 0; // Stop the car
                startCarMovement();
            }
        });
        imageLabel.add(stopButton);

        reverseButton = new JButton("Reverse");
        reverseButton.setBounds(10, 130, 80, 30);
        reverseButton.setForeground(new Color(255, 255, 255));
        reverseButton.setBackground(new Color(30, 41, 73, 228));
        reverseButton.setFont(new Font("Railway",Font.BOLD,10));
        reverseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                greenSignalPanel.setBackground(Color.BLACK);
                yellowSignalPanel.setBackground(Color.BLACK);
                redSignalPanel.setBackground(Color.BLACK);
                direction = -1; // Set direction to reverse
                carSpeed = 1 ;  // Reverse at fast speed
                startCarMovement();
            }
        });
        imageLabel.add(reverseButton);

        // Timer to move the car
        carMoveTimer = new Timer(10, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (carSpeed > 0) {
                    carXPosition += direction * carSpeed; // Move the car based on direction
                    carPanel.setBounds(carXPosition, 310, 80, 40); // Move the car

                    // Stop the car if it goes out of bounds
                    if (carXPosition >= getWidth() || carXPosition <= 0) {
                        carMoveTimer.stop();
                    }
                }
            }
        });

        setVisible(true);
    }

    // Method to start car movement
    private void startCarMovement() {
        carMoveTimer.start();  // Start or resume the car movement based on the speed and direction
    }

    public static void main(String[] args) {
        new TrafficSignalProject();
    }
}
