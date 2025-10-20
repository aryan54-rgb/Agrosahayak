import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AgroSahayak extends JFrame implements ActionListener {

    JComboBox<String> soilBox, seasonBox, cropBox;
    JTextArea resultArea;
    JButton getBtn, saveBtn, clearBtn;

    public AgroSahayak() {
        setTitle("🌾 AgroSahayak - Smart Advisory System");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel input = new JPanel(new GridLayout(4, 2, 10, 10));
        input.setBorder(BorderFactory.createTitledBorder("Enter Farm Details"));

        soilBox = new JComboBox<>(new String[]{"Loamy", "Sandy", "Clay", "Black"});
        seasonBox = new JComboBox<>(new String[]{"Kharif", "Rabi", "Zaid"});
        cropBox = new JComboBox<>(new String[]{"Wheat", "Rice", "Cotton", "Soybean", "None"});

        input.add(new JLabel("Soil Type:")); input.add(soilBox);
        input.add(new JLabel("Season:")); input.add(seasonBox);
        input.add(new JLabel("Last Crop:")); input.add(cropBox);

        getBtn = new JButton("Get Advisory");
        saveBtn = new JButton("Save");
        clearBtn = new JButton("Clear");
        input.add(getBtn); input.add(saveBtn);
        input.add(clearBtn);

        resultArea = new JTextArea(8, 40);
        resultArea.setEditable(false);
        resultArea.setBorder(BorderFactory.createTitledBorder("Advisory Output"));

        add(input, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        getBtn.addActionListener(this);
        saveBtn.addActionListener(this);
        clearBtn.addActionListener(e -> resultArea.setText(""));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == getBtn) {
                FarmerInput fi = new FarmerInput(
                        (String) soilBox.getSelectedItem(),
                        (String) seasonBox.getSelectedItem(),
                        (String) cropBox.getSelectedItem()
                );
                String advice = AdvisoryEngine.getAdvice(fi.getSoilType(), fi.getSeason(), fi.getLastCrop());
                resultArea.setText(advice);
            } else if (e.getSource() == saveBtn) {
                FileHandler.saveAdvice(resultArea.getText());
                JOptionPane.showMessageDialog(this, "Advice saved successfully!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AgroSahayak().setVisible(true));
    }
}
