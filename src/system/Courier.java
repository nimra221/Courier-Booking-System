package system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Base Class
abstract class Parcel {
    float weight;

    Parcel(float weight) {
        this.weight = weight;
    }

    abstract float calculateCost();
}

// Local Parcel
class LocalParcel extends Parcel {
    LocalParcel(float weight) {
        super(weight);
    }

    float calculateCost() {
        return weight * 10;
    }
}

// National Parcel
class NationalParcel extends Parcel {
    NationalParcel(float weight) {
        super(weight);
    }

    float calculateCost() {
        return (weight * 20) + 100;
    }
}

// International Parcel
class InternationalParcel extends Parcel {
    InternationalParcel(float weight) {
        super(weight);
    }

    float calculateCost() {
        return (weight * 50) + 500;
    }
}

// GUI Class
public class Courier extends JFrame {

    JTextField weightField;
    JComboBox<String> typeBox;
    JLabel resultLabel;

    public Courier() {

        setTitle("Courier Booking System");
        setSize(400, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Enter Weight:"));
        weightField = new JTextField(10);
        add(weightField);

        add(new JLabel("Select Type:"));
        typeBox = new JComboBox<>(new String[]{
                "Local", "National", "International"
        });
        add(typeBox);

        JButton btn = new JButton("Calculate Cost");
        add(btn);

        resultLabel = new JLabel("Total Cost: ");
        add(resultLabel);

        // Button Action
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                float weight = Float.parseFloat(weightField.getText());
                String type = (String) typeBox.getSelectedItem();

                Parcel parcel;

                if (type.equals("Local")) {
                    parcel = new LocalParcel(weight);
                } 
                else if (type.equals("National")) {
                    parcel = new NationalParcel(weight);
                } 
                else {
                    parcel = new InternationalParcel(weight);
                }

                float cost = parcel.calculateCost();
                resultLabel.setText("Total Cost: " + cost);
            }
        });
    }

    public static void main(String[] args) {
        new Courier().setVisible(true);
    }
}