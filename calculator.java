
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ADVCAL extends JFrame implements ActionListener {

    JTextField display;
    JTextArea historyArea;
    String operator = "";
    double num1 = 0, num2 = 0, result = 0;
    ArrayList<String> history = new ArrayList<>();

    ADVCAL() {
        setTitle("Advanced Calculator with History");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        add(display, BorderLayout.NORTH);

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Arial", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(historyArea);
        scrollPane.setPreferredSize(new Dimension(500, 150));
        add(scrollPane, BorderLayout.SOUTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 4, 10, 10));
        String[] buttons = {
            "C", "<-", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "=", "^",
            "sin", "cos", "tan", "sqrt"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 22));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        try {
            if (input.matches("[0-9]|") || input.equals(".")) {
                display.setText(display.getText() + input);
            } else if (input.equals("C")) {
                display.setText("");
                operator = "";
                num1 = num2 = result = 0;
            } else if (input.equals("<")) {
                String text = display.getText();
                if (!text.isEmpty()) display.setText(text.substring(0, text.length() - 1));
            } else if (input.equals("+")) {
                num1 = Double.parseDouble(display.getText());
                operator = "+";
                display.setText("");
            } else if (input.equals("-")) {
                num1 = Double.parseDouble(display.getText());
                operator = "-";
                display.setText("");
            } else if (input.equals("*")) {
                num1 = Double.parseDouble(display.getText());
                operator = "*";
                display.setText("");
            } else if (input.equals("/")) {
                num1 = Double.parseDouble(display.getText());
                operator = "/";
                display.setText("");
            } else if (input.equals("%")) {
                num1 = Double.parseDouble(display.getText());
                operator = "%";
                display.setText("");
            } else if (input.equals("^")) {
                num1 = Double.parseDouble(display.getText());
                operator = "^";
                display.setText("");
            } else if (input.equals("sqrt")) {
                num1 = Double.parseDouble(display.getText());
                result = Math.sqrt(num1);
                display.setText(String.valueOf(result));
                addToHistory("sqrt(" + num1 + ") = " + result);
            } else if (input.equals("sin")) {
                num1 = Double.parseDouble(display.getText());
                result = Math.sin(Math.toRadians(num1));
                display.setText(String.valueOf(result));
                addToHistory("sin(" + num1 + ") = " + result);
            } else if (input.equals("cos")) {
                num1 = Double.parseDouble(display.getText());
                result = Math.cos(Math.toRadians(num1));
                display.setText(String.valueOf(result));
                addToHistory("cos(" + num1 + ") = " + result);
            } else if (input.equals("tan")) {
                num1 = Double.parseDouble(display.getText());
                result = Math.tan(Math.toRadians(num1));
                display.setText(String.valueOf(result));
                addToHistory("tan(" + num1 + ") = " + result);
            } else if (input.equals("=")) {
                num2 = Double.parseDouble(display.getText());
                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/": result = num2 == 0 ? 0 : num1 / num2; break;
                    case "%": result = num1 % num2; break;
                    case "^": result = Math.pow(num1, num2); break;
                }
                display.setText(String.valueOf(result));
                addToHistory(num1 + " " + operator + " " + num2 + " = " + result);
            }
        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    private void addToHistory(String entry) {
        history.add(entry);
        historyArea.setText(String.join("\n", history));
    }

    public static void main(String[] args) {
        new ADVCAL();
    }
}
