package a_lambda_function_interface;

import javax.swing.*;
import java.awt.*;

public class MyWindow {
    public static void main(String[] args) {

        //Window: Object JFrame
        JFrame frame = new JFrame("My Window");
        frame.setSize(400,400);
        frame.setLayout(new FlowLayout());

         //create button and add in JFrame
        JButton button = new JButton("Click Me !!");

        button.addActionListener((e)->{
            System.out.println("Button Click");
            JOptionPane.showMessageDialog(null, "Hello There!");
        });

        frame.add(button);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
