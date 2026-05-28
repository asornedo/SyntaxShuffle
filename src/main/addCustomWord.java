package main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class addCustomWord {

    public static GameState currentState = GameState.CUSTOM_WORD;
    public static JFrame frame;

    public static void updateGUI(JFrame frame) {

        frame.getContentPane().removeAll();
        frame.repaint();
        frame.setSize(1366, 768);


        frame.setLayout(null);

        MusicPlayer.stopMusic();

        File musicFile = MusicPlayer.getRandomMusicFile("sounds/MSFX");
        if (musicFile != null) {
            MusicPlayer.playMusic(musicFile);
        }

        JButton backButton = createImageButton("", "images/DIFF/BACK1.png", "images/DIFF/BACK2.png", "images/DIFF/BACK3.png");
        backButton.setBounds(10, 30, 110, 95);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                MainMenu.currentState = GameState.MAIN_MENU;
                MainMenu.updateGUI(frame);
            }
        });
        frame.add(backButton);

        final BufferedImage backgroundImage2;
        try {
            backgroundImage2 = ImageIO.read(new File("images/ACW/ACW.png"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }


        JLabel customWordLabel = new JLabel("Please Enter Word:");
        customWordLabel.setBounds(150, 200, 500, 30);
        customWordLabel.setFont(new Font("Impact", Font.ITALIC, 30));
        customWordLabel.setForeground(java.awt.Color.WHITE);
        frame.add(customWordLabel);


        JTextField customWordField = new JTextField();
        customWordField.setBounds(200, 240, 950, 40);
        customWordField.setFont(new Font("Impact", Font.PLAIN, 20));
        frame.add(customWordField);


        JLabel customHintLabel = new JLabel("Please Enter Hint:");
        customHintLabel.setBounds(150, 300, 500, 30);
        customHintLabel.setFont(new Font("Impact", Font.ITALIC, 30));
        customHintLabel.setForeground(java.awt.Color.WHITE);
        frame.add(customHintLabel);


        JTextField customHintField = new JTextField();
        customHintField.setBounds(200, 340, 950, 40);
        customHintField.setFont(new Font("Impact", Font.PLAIN, 20));
        frame.add(customHintField);

        JButton submitButton = createImageButton("", "images/SUBMIT1.png", "images/SUBMIT2.png", "images/SUBMIT3.png");
        submitButton.setBounds(430, 410, 452, 160);
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                String customWord = customWordField.getText();
                String customHint = customHintField.getText();
                String combined = customWord + ", " + customHint + "\n";
                try {
                    Files.write(Paths.get("WordHint.txt"), combined.getBytes(), StandardOpenOption.APPEND);
                    JOptionPane.showMessageDialog(frame, "Added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    customWordField.setText("");
                    customHintField.setText("");
                    updateGUI(frame);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });
        frame.add(submitButton);

        JLabel backgroundLabel = new JLabel(new ImageIcon(backgroundImage2));


        backgroundLabel.setBounds(0, 0, 1366, 768);


        frame.add(backgroundLabel);


        frame.setVisible(true);
    }

    private static JButton createImageButton(String text, String iconPath, String rolloverIconPath, String pressedIconPath) {
        JButton button = new JButton(text);
        try {
            ImageIcon icon = new ImageIcon(ImageIO.read(new File(iconPath)));
            ImageIcon rolloverIcon = new ImageIcon(ImageIO.read(new File(rolloverIconPath)));
            ImageIcon pressedIcon = new ImageIcon(ImageIO.read(new File(pressedIconPath)));
            button.setIcon(icon);
            button.setRolloverIcon(rolloverIcon);
            button.setPressedIcon(pressedIcon);
            button.setContentAreaFilled(false);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return button;
    }
}