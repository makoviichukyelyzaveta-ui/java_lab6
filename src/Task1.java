import javax.swing.*;
import java.awt.*;

public class Task1 extends JFrame {
    private final JTextField heightField = new JTextField(12);
    private final JTextField weightField = new JTextField(12);
    private final JLabel resultLabel = new JLabel("Введіть зріст і вагу та натисніть «Розрахувати ІМТ».", SwingConstants.CENTER);

    public Task1() {
        super("Завдання 1 (Варіант 4) — Калькулятор ІМТ");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(440, 220);
        setLocationRelativeTo(null);

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
        formPanel.add(new JLabel("Зріст (см):"));
        formPanel.add(heightField);
        formPanel.add(new JLabel("Вага (кг):"));
        formPanel.add(weightField);

        JButton calcButton = new JButton("Розрахувати ІМТ");
        calcButton.addActionListener(e -> calculateBmi());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(calcButton);

        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
        resultLabel.setFont(resultLabel.getFont().deriveFont(Font.BOLD, 13f));
        outputPanel.add(resultLabel, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(formPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(outputPanel, BorderLayout.SOUTH);
    }

    private void calculateBmi() {
        try {
            double heightCm = Double.parseDouble(heightField.getText().trim().replace(',', '.'));
            double weightKg = Double.parseDouble(weightField.getText().trim().replace(',', '.'));

            if (heightCm < 50 || heightCm > 250) {
                JOptionPane.showMessageDialog(
                        this,
                        "Зріст має бути у реальному діапазоні від 50 до 250 см.",
                        "Помилка введення",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (weightKg < 10 || weightKg > 350) {
                JOptionPane.showMessageDialog(
                        this,
                        "Вага має бути у реальному діапазоні від 10 до 350 кг.",
                        "Помилка введення",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            double heightMeters = heightCm / 100.0;
            double bmi = weightKg / (heightMeters * heightMeters);
            String verdict = getVerdict(bmi);

            resultLabel.setText(String.format("ІМТ: %.2f — %s", bmi, verdict));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Будь ласка, введіть коректні числові значення зросту та ваги.",
                    "Некоректний формат",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String getVerdict(double bmi) {
        if (bmi < 18.5) {
            return "Недостатня вага";
        } else if (bmi < 25.0) {
            return "Норма";
        } else if (bmi < 30.0) {
            return "Надлишкова вага";
        } else {
            return "Ожиріння";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task1().setVisible(true));
    }
}