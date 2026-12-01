import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Task2 extends JFrame {
    private final JTextField guestNameField = new JTextField(20);
    private final JComboBox<String> roomTypeCombo = new JComboBox<>(new String[]{
            "Стандарт (1200 грн/доба)",
            "Люкс (2500 грн/доба)"
    });

    private final JCheckBox breakfastBox = new JCheckBox("Сніданок (+250 грн)");
    private final JCheckBox transferBox = new JCheckBox("Трансфер (+400 грн)");
    private final JCheckBox parkingBox = new JCheckBox("Парковка (+150 грн)");

    private final JRadioButton cashRadio = new JRadioButton("Готівка", true);

    public Task2() {
        super("Завдання 2 (Варіант 4) — Бронювання номера в готелі");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 340);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        ButtonGroup paymentGroup = new ButtonGroup();
        paymentGroup.add(cashRadio);
        JRadioButton cardRadio = new JRadioButton("Картка");
        paymentGroup.add(cardRadio);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 5, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ПІБ гостя
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        mainPanel.add(new JLabel("ПІБ гостя:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(guestNameField, gbc);

        // Тип номера
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        mainPanel.add(new JLabel("Тип номера:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(roomTypeCombo, gbc);

        // Додаткові послуги
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        mainPanel.add(new JLabel("Додаткові послуги:"), gbc);

        JPanel servicesPanel = new JPanel(new GridLayout(3, 1, 2, 2));
        servicesPanel.add(breakfastBox);
        servicesPanel.add(transferBox);
        servicesPanel.add(parkingBox);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(servicesPanel, gbc);

        // Спосіб оплати
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(new JLabel("Спосіб оплати:"), gbc);

        JPanel paymentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        paymentPanel.add(cashRadio);
        paymentPanel.add(cardRadio);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(paymentPanel, gbc);

        // Кнопки
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        JButton bookButton = new JButton("Забронювати");
        JButton resetButton = new JButton("Скинути");

        bookButton.addActionListener(e -> showBookingSummaryDialog());
        resetButton.addActionListener(e -> resetForm());

        buttonsPanel.add(bookButton);
        buttonsPanel.add(resetButton);

        add(mainPanel, BorderLayout.CENTER);
        add(buttonsPanel, BorderLayout.SOUTH);
    }

    private void resetForm() {
        guestNameField.setText("");
        roomTypeCombo.setSelectedIndex(0);
        breakfastBox.setSelected(false);
        transferBox.setSelected(false);
        parkingBox.setSelected(false);
        cashRadio.setSelected(true);
    }

    private void showBookingSummaryDialog() {
        String guestName = guestNameField.getText().trim();
        if (guestName.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Введіть ПІБ гостя перед бронюванням.",
                    "Незаповнене поле",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        boolean isLuxury = roomTypeCombo.getSelectedIndex() == 1;
        String roomName = isLuxury ? "Люкс" : "Стандарт";
        int total = isLuxury ? 2500 : 1200;

        List<String> extras = new ArrayList<>();
        if (breakfastBox.isSelected()) {
            extras.add("Сніданок (250 грн)");
            total += 250;
        }
        if (transferBox.isSelected()) {
            extras.add("Трансфер (400 грн)");
            total += 400;
        }
        if (parkingBox.isSelected()) {
            extras.add("Парковка (150 грн)");
            total += 150;
        }

        String paymentMethod = cashRadio.isSelected() ? "Готівка" : "Картка";
        String extrasText = extras.isEmpty() ? "Немає" : String.join(", ", extras);

        String summary = "Підтвердження бронювання\n"
                + "Гість: " + guestName + "\n"
                + "Тип номера: " + roomName + "\n"
                + "Додаткові послуги: " + extrasText + "\n"
                + "Спосіб оплати: " + paymentMethod + "\n"
                + "Загальна сума: " + total + " грн";

        JDialog dialog = new JDialog(this, "Підсумок бронювання", true);
        dialog.setSize(380, 250);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));

        JTextArea area = new JTextArea(summary);
        area.setEditable(false);
        area.setMargin(new Insets(12, 12, 12, 12));
        dialog.add(new JScrollPane(area), BorderLayout.CENTER);

        JButton okButton = new JButton("OK");
        okButton.addActionListener(e -> dialog.dispose());
        JPanel okPanel = new JPanel();
        okPanel.add(okButton);
        dialog.add(okPanel, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task2().setVisible(true));
    }
}