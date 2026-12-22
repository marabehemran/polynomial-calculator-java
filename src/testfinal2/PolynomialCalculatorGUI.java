package testfinal2;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class PolynomialCalculatorGUI extends JFrame {
    private JTextField polyField1 = new JTextField(10);
    private JTextField polyField2 = new JTextField(10);
    private JTextField evalField = new JTextField(5);
    private final JTextArea outputArea = new JTextArea(8, 30);
    private final JButton addBtn = new JButton("Add");
    private final JButton subBtn = new JButton("Subtract");
    private final JButton mulBtn = new JButton("Multiply");
    private final JButton divBtn = new JButton("Divide");
    private final JButton evalP1Btn = new JButton("Eval P1");
    private final JButton evalP2Btn = new JButton("Eval P2");
    private final JButton evalResBtn = new JButton("Eval Result");
    private final JButton infixBtn = new JButton("Show Infix");
    private final JButton prefixBtn = new JButton("Show Prefix");
    private final JButton postfixBtn = new JButton("Show Postfix");
    private final JButton solveBtn = new JButton("Solve X");
    private Polynomial lastResult;

    public PolynomialCalculatorGUI() {
        super("Polynomial Calculator");
        JButton[] noteBtns;
        JButton[] opsBtns;
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(765, 370);
        this.setLocationRelativeTo(null);
        JPanel emailPanel = new JPanel();
        emailPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        emailPanel.setBorder(BorderFactory.createTitledBorder("User Authentication"));
        JLabel emailLabel = new JLabel("Email:");
        final JTextField emailField = new JTextField(15);
        final JButton validateBtn = new JButton("Validate Email");
        emailPanel.add(emailLabel);
        emailPanel.add(emailField);
        emailPanel.add(validateBtn);
        final JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Polynomial Input"));
        JLabel p1Label = new JLabel("P1:");
        JLabel p2Label = new JLabel("P2:");
        JLabel xLabel = new JLabel("X:");
        inputPanel.add(p1Label);
        inputPanel.add(this.polyField1);
        inputPanel.add(p2Label);
        inputPanel.add(this.polyField2);
        inputPanel.add(xLabel);
        inputPanel.add(this.evalField);
        inputPanel.setVisible(false);
        JPanel opsPanel = new JPanel();
        opsPanel.setLayout(new GridLayout(3, 3, 10, 10));
        opsPanel.setBorder(BorderFactory.createTitledBorder("Operations"));
        for (JButton b : opsBtns = new JButton[]{this.addBtn, this.subBtn, this.mulBtn, this.divBtn, this.evalP1Btn, this.evalP2Btn, this.evalResBtn}) {
            opsPanel.add(b);
        }
        JPanel notationPanel = new JPanel();
        notationPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        notationPanel.setBorder(BorderFactory.createTitledBorder("Notation"));
        for (JButton b : noteBtns = new JButton[]{this.infixBtn, this.prefixBtn, this.postfixBtn, this.solveBtn}) {
            notationPanel.add(b);
        }
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BorderLayout());
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(inputPanel);
        JPanel middlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        middlePanel.add(opsPanel);
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(notationPanel);
        controlPanel.add(topPanel, BorderLayout.NORTH);
        controlPanel.add(middlePanel, BorderLayout.CENTER);
        controlPanel.add(bottomPanel, BorderLayout.SOUTH);
        this.outputArea.setEditable(false);
        JScrollPane outputScroll = new JScrollPane(this.outputArea);
        outputScroll.setBorder(BorderFactory.createTitledBorder("Output"));
        this.add(emailPanel, BorderLayout.NORTH);
        this.add(controlPanel, BorderLayout.CENTER);
        this.add(outputScroll, BorderLayout.EAST);
        for (JButton b : opsBtns) {
            b.setEnabled(false);
        }
        for (JButton b : noteBtns) {
            b.setEnabled(false);
        }
        validateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String email = emailField.getText();
                if (!PolynomialCalculatorGUI.this.isValidEmail(email)) {
                    JOptionPane.showMessageDialog(null, "Invalid email address!");
                    return;
                }
                emailField.setEditable(false);
                validateBtn.setEnabled(false);
                inputPanel.setVisible(true);
                for (JButton b : opsBtns) {
                    b.setEnabled(true);
                }
                for (JButton b : noteBtns) {
                    b.setEnabled(true);
                }
            }
        });
        this.addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PolynomialCalculatorGUI.this.handleOperation("Add");
            }
        });
        this.subBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PolynomialCalculatorGUI.this.handleOperation("Subtract");
            }
        });
        this.mulBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PolynomialCalculatorGUI.this.handleOperation("Multiply");
            }
        });
        this.divBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PolynomialCalculatorGUI.this.handleOperation("Divide");
            }
        });
        this.evalP1Btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PolynomialCalculatorGUI.this.handleOperation("Eval P1");
            }
        });
        this.evalP2Btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PolynomialCalculatorGUI.this.handleOperation("Eval P2");
            }
        });
        this.evalResBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double x;
                if (PolynomialCalculatorGUI.this.lastResult == null) {
                    PolynomialCalculatorGUI.this.outputArea.append("Please perform an operation first to obtain the polynomial.\n");
                    return;
                }
                try {
                    x = Double.parseDouble(PolynomialCalculatorGUI.this.evalField.getText());
                }
                catch (NumberFormatException ex) {
                    PolynomialCalculatorGUI.this.outputArea.append("Error: Please enter a valid numeric value for X\n");
                    return;
                }
                double value = PolynomialCalculatorGUI.this.lastResult.evaluate(x);
                PolynomialCalculatorGUI.this.outputArea.append("Result(" + x + ") = " + value + "\n");
            }
        });
        this.infixBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (PolynomialCalculatorGUI.this.lastResult != null) {
                    PolynomialCalculatorGUI.this.outputArea.append("Infix: " + PolynomialCalculatorGUI.this.lastResult + "\n");
                }
            }
        });
        this.prefixBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (PolynomialCalculatorGUI.this.lastResult != null) {
                    String s = PolynomialCalculatorGUI.this.lastResult.toString().replace(" ", "");
                    PolynomialCalculatorGUI.this.outputArea.append("Prefix: " + Polynomial.infixToPrefix(s) + "\n");
                }
            }
        });
        this.postfixBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (PolynomialCalculatorGUI.this.lastResult != null) {
                    String s = PolynomialCalculatorGUI.this.lastResult.toString().replace(" ", "");
                    PolynomialCalculatorGUI.this.outputArea.append("Postfix: " + Polynomial.infixToPostfix(s) + "\n");
                }
            }
        });
        this.solveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (PolynomialCalculatorGUI.this.lastResult == null) {
                    PolynomialCalculatorGUI.this.outputArea.append("Perform an operation first to obtain the polynomial.\n");
                    return;
                }
                double[] roots = Polynomial.findRoots(PolynomialCalculatorGUI.this.lastResult);
                if (roots.length == 0) {
                    PolynomialCalculatorGUI.this.outputArea.append("No real roots.\n");
                } else {
                    PolynomialCalculatorGUI.this.outputArea.append("Roots: ");
                    for (double r : roots) {
                        PolynomialCalculatorGUI.this.outputArea.append(r + "  ");
                    }
                    PolynomialCalculatorGUI.this.outputArea.append("\n");
                }
            }
        });
        this.setVisible(true);
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        if (email.contains(" ")) {
            return false;
        }
        int at = email.indexOf('@');
        if (at <= 0 || at != email.lastIndexOf('@')) {
            return false;
        }
        String dom = email.substring(at + 1);
        int dot = dom.indexOf('.');
        return dot > 0 && dot < dom.length() - 1;
    }

    private void handleOperation(String op) {
        try {
            Polynomial p1 = Polynomial.parse(this.polyField1.getText());
            Polynomial p2 = Polynomial.parse(this.polyField2.getText());
            this.outputArea.setText("");
            switch (op) {
                case "Add": {
                    this.lastResult = Polynomial.add(p1, p2);
                    this.outputArea.append("P1 + P2 = " + this.lastResult + "\n");
                    break;
                }
                case "Subtract": {
                    this.lastResult = Polynomial.subtract(p1, p2);
                    this.outputArea.append("P1 - P2 = " + this.lastResult + "\n");
                    break;
                }
                case "Multiply": {
                    this.lastResult = Polynomial.multiply(p1, p2);
                    this.outputArea.append("P1 * P2 = " + this.lastResult + "\n");
                    break;
                }
                case "Divide": {
                    Polynomial[] qr = Polynomial.divide(p1, p2);
                    this.outputArea.append("Quotient: " + qr[0] + "\n");
                    this.outputArea.append("Remainder: " + qr[1] + "\n");
                    this.lastResult = qr[0];
                    break;
                }
                case "Eval P1": {
                    double x1 = Double.parseDouble(this.evalField.getText());
                    this.outputArea.append("P1(" + x1 + ") = " + p1.evaluate(x1) + "\n");
                    break;
                }
                case "Eval P2": {
                    double x2 = Double.parseDouble(this.evalField.getText());
                    this.outputArea.append("P2(" + x2 + ") = " + p2.evaluate(x2) + "\n");
                }
            }
        }
        catch (Exception ex) {
            this.outputArea.setText("Input error: " + ex.getMessage() + "\n");
        }
    }
}
