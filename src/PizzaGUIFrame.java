import javax.swing.*;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;

public class PizzaGUIFrame extends JFrame {
    private JRadioButton thinCrust, regularCrust, deepDishCrust;
    private JComboBox<String> sizeBox;
    private JCheckBox[] toppingCheckboxes;
    private JTextArea receiptArea;
    private ButtonGroup crustGroup;

    public PizzaGUIFrame() {
        setTitle("Pizza Order Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 700);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(1, 3));

        JPanel crustPanel = new JPanel();
        crustPanel.setBorder(new TitledBorder(new EtchedBorder(), "Crust"));
        thinCrust = new JRadioButton("Thin");
        regularCrust = new JRadioButton("Regular");
        deepDishCrust = new JRadioButton("Deep-dish");
        crustGroup = new ButtonGroup();
        crustGroup.add(thinCrust);
        crustGroup.add(regularCrust);
        crustGroup.add(deepDishCrust);
        crustPanel.add(thinCrust);
        crustPanel.add(regularCrust);
        crustPanel.add(deepDishCrust);
        regularCrust.setSelected(true);

        JPanel sizePanel = new JPanel();
        sizePanel.setBorder(new TitledBorder(new EtchedBorder(), "Size"));
        String[] sizes = {"Small", "Medium", "Large", "Super"};
        sizeBox = new JComboBox<>(sizes);
        sizePanel.add(sizeBox);

        JPanel toppingsPanel = new JPanel(new GridLayout(3, 2));
        toppingsPanel.setBorder(new TitledBorder(new EtchedBorder(), "Toppings ($1.00 each)"));
        String[] toppingNames = {"Pepperoni", "Spinach", "Mushrooms", "Goat Cheese", "Parmesan", "Bacon"};
        toppingCheckboxes = new JCheckBox[toppingNames.length];
        for (int i = 0; i < toppingNames.length; i++) {
            toppingCheckboxes[i] = new JCheckBox(toppingNames[i]);
            toppingsPanel.add(toppingCheckboxes[i]);
        }

        inputPanel.add(crustPanel);
        inputPanel.add(sizePanel);
        inputPanel.add(toppingsPanel);
        add(inputPanel, BorderLayout.NORTH);

        receiptArea = new JTextArea(15, 40);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(receiptArea);
        JPanel receiptPanel = new JPanel();
        receiptPanel.setBorder(new TitledBorder(new EtchedBorder(), "Order Summary"));
        receiptPanel.add(scrollPane);
        add(receiptPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton orderBtn = new JButton("Order");
        JButton clearBtn = new JButton("Clear");
        JButton quitBtn = new JButton("Quit");

        buttonPanel.add(orderBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(quitBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        orderBtn.addActionListener(e -> generateOrder());
        clearBtn.addActionListener(e -> clearForm());
        quitBtn.addActionListener(e -> {
            int res = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Exit", JOptionPane.YES_NO_OPTION);
            if (res == JOptionPane.YES_OPTION) System.exit(0);
        });
    }

    private void generateOrder() {
        StringBuilder sb = new StringBuilder();
        double subTotal = 0;

        String crust = "";
        if (thinCrust.isSelected()) crust = "Thin";
        else if (regularCrust.isSelected()) crust = "Regular";
        else if (deepDishCrust.isSelected()) crust = "Deep-dish";

        String size = (String) sizeBox.getSelectedItem();
        double sizePrice = switch (size) {
            case "Small" -> 8.00;
            case "Medium" -> 12.00;
            case "Large" -> 16.00;
            case "Super" -> 20.00;
            default -> 0.00;
        };
        subTotal += sizePrice;

        sb.append("=========================================\n");
        sb.append(String.format("%-30s $%6.2f\n", crust + " & " + size, sizePrice));

        ArrayList<String> selectedToppings = new ArrayList<>();
        for (JCheckBox cb : toppingCheckboxes) {
            if (cb.isSelected()) {
                selectedToppings.add(cb.getText());
                subTotal += 1.00;
                sb.append(String.format("%-30s $%6.2f\n", cb.getText(), 1.00));
            }
        }

        if (selectedToppings.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select at least one ingredient.");
            return;
        }

        double tax = subTotal * 0.07;
        double total = subTotal + tax;

        sb.append("\n");
        sb.append(String.format("%-30s $%6.2f\n", "Sub-total:", subTotal));
        sb.append(String.format("%-30s $%6.2f\n", "Tax:", tax));
        sb.append("-----------------------------------------\n");
        sb.append(String.format("%-30s $%6.2f\n", "Total:", total));
        sb.append("=========================================\n");

        receiptArea.setText(sb.toString());
    }

    private void clearForm() {
        regularCrust.setSelected(true);
        sizeBox.setSelectedIndex(0);
        for (JCheckBox cb : toppingCheckboxes) cb.setSelected(false);
        receiptArea.setText("");
    }
}