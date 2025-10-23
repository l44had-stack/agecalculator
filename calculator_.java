import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame {
    private JTextField display;
    private JButton[] numberButtons;
    private JButton[] operatorButtons;
    private JButton equalsButton;
    private JButton clearButton;
    
    private double firstNumber = 0;
    private String operator = "";
    private boolean operatorPressed = false;
    
    public Calculator() {
        setTitle("Simple Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initializeComponents();
        layoutComponents();
        addEventListeners();
    }
    
    private void initializeComponents() {
        // Display field
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setText("0");
        
        // Number buttons (0-9)
        numberButtons = new JButton[10];
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].setFont(new Font("Arial", Font.BOLD, 16));
        }
        
        // Operator buttons
        operatorButtons = new JButton[4];
        operatorButtons[0] = new JButton("+");
        operatorButtons[1] = new JButton("-");
        operatorButtons[2] = new JButton("*");
        operatorButtons[3] = new JButton("/");
        
        for (JButton button : operatorButtons) {
            button.setFont(new Font("Arial", Font.BOLD, 16));
            button.setBackground(new Color(255, 165, 0));
            button.setForeground(Color.WHITE);
        }
        
        // Equals button
        equalsButton = new JButton("=");
        equalsButton.setFont(new Font("Arial", Font.BOLD, 16));
        equalsButton.setBackground(new Color(0, 128, 0));
        equalsButton.setForeground(Color.WHITE);
        
        // Clear button
        clearButton = new JButton("C");
        clearButton.setFont(new Font("Arial", Font.BOLD, 16));
        clearButton.setBackground(new Color(220, 20, 60));
        clearButton.setForeground(Color.WHITE);
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        // Add display at the top
        add(display, BorderLayout.NORTH);
        
        // Create button panel
        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Add buttons to panel
        buttonPanel.add(clearButton);
        buttonPanel.add(new JLabel("")); // Empty space
        buttonPanel.add(new JLabel("")); // Empty space
        buttonPanel.add(operatorButtons[3]); // /
        
        buttonPanel.add(numberButtons[7]);
        buttonPanel.add(numberButtons[8]);
        buttonPanel.add(numberButtons[9]);
        buttonPanel.add(operatorButtons[2]); // *
        
        buttonPanel.add(numberButtons[4]);
        buttonPanel.add(numberButtons[5]);
        buttonPanel.add(numberButtons[6]);
        buttonPanel.add(operatorButtons[1]); // -
        
        buttonPanel.add(numberButtons[1]);
        buttonPanel.add(numberButtons[2]);
        buttonPanel.add(numberButtons[3]);
        buttonPanel.add(operatorButtons[0]); // +
        
        buttonPanel.add(numberButtons[0]);
        buttonPanel.add(new JLabel("")); // Empty space
        buttonPanel.add(new JLabel("")); // Empty space
        buttonPanel.add(equalsButton);
        
        add(buttonPanel, BorderLayout.CENTER);
    }
    
    private void addEventListeners() {
        // Number button listeners
        for (int i = 0; i < 10; i++) {
            final int number = i;
            numberButtons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (operatorPressed) {
                        display.setText(String.valueOf(number));
                        operatorPressed = false;
                    } else {
                        String currentText = display.getText();
                        if (currentText.equals("0")) {
                            display.setText(String.valueOf(number));
                        } else {
                            display.setText(currentText + number);
                        }
                    }
                }
            });
        }
        
        // Operator button listeners
        for (int i = 0; i < operatorButtons.length; i++) {
            final String op = operatorButtons[i].getText();
            operatorButtons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (!operator.isEmpty() && !operatorPressed) {
                        calculate();
                    }
                    firstNumber = Double.parseDouble(display.getText());
                    operator = op;
                    operatorPressed = true;
                }
            });
        }
        
        // Equals button listener
        equalsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate();
            }
        });
        
        // Clear button listener
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText("0");
                firstNumber = 0;
                operator = "";
                operatorPressed = false;
            }
        });
    }
    
    private void calculate() {
        if (operator.isEmpty()) return;
        
        try {
            double secondNumber = Double.parseDouble(display.getText());
            double result = 0;
            
            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (secondNumber == 0) {
                        JOptionPane.showMessageDialog(this, "Error: Division by zero!", "Error", JOptionPane.ERROR_MESSAGE);
                        display.setText("0");
                        firstNumber = 0;
                        operator = "";
                        operatorPressed = false;
                        return;
                    }
                    result = firstNumber / secondNumber;
                    break;
            }
            
            // Format result to remove unnecessary decimal places
            if (result == (long) result) {
                display.setText(String.valueOf((long) result));
            } else {
                display.setText(String.valueOf(result));
            }
            
            operator = "";
            operatorPressed = true;
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format!", "Error", JOptionPane.ERROR_MESSAGE);
            display.setText("0");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                new Calculator().setVisible(true);
            }
        });
    }
}
