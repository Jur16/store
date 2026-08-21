import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Main {

    static JFrame frame = new JFrame("frame");
    static JLabel text = new JLabel("Please enter the your currency you want to calculate!");
    static JTextField textField = new JTextField();
    static JTextField currencyField = new JTextField();

    static double money = 10.0;
    static double usd = 1.16;
    static double rbl = 98.32;

    public static void main(String[] args){
        openGUI();
    }

    public static void openGUI() {

        frame.setSize(950, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JFrame.setDefaultLookAndFeelDecorated(true);

        text.setBounds(325, 150, 400, 30);

        textField.setBounds(375, 275, 200, 30);
        currencyField.setBounds(375, 200, 200, 30);

        JButton button = new JButton("Enter!");
        button.setBounds(375, 310, 200, 30);

        JButton button2 = new JButton("Enter!");
        button2.setBounds(375, 235, 200, 30);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String textFromTextfield = textField.getText();
                calculator(textFromTextfield);
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String textFromCurrencyfield = currencyField.getText();

            }
        });

        frame.add(text);
        frame.add(textField);
        frame.add(currencyField);
        frame.add(button);
        frame.add(button2);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public static void calculator(String textFromTextfield) {

        if(textFromTextfield.equals("rubel")) {
            System.out.println("You have " + money * rbl + " Rubels!");
            text.setText("You have " + money * rbl + "Rubels!");
        } else if (textFromTextfield.equals("dollar")) {
            System.out.println("You have " + money * usd + "USD!");
            text.setText("You have " + money * usd + "USD!");
        } else {
            System.out.println("Currency Error!");
            text.setText("Sorry we don´t have this currency in our System!");
        }
    }

    public static void currency(String textFromCurrencyfield) {
    }
}