package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class MainMenu {
    public static GameState currentState = GameState.MAIN_MENU;
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame();
            updateGUI(frame);
            frame.setVisible(true);
        });
    }
    public static void updateGUI(JFrame frame) {

        frame.getContentPane().removeAll();
        frame.repaint();

        frame.getContentPane().removeAll();
        frame.repaint();

        MusicPlayer.stopMusic(); // Stop the current audio

        File musicFile = MusicPlayer.getRandomMusicFile("sounds/MSFX");
        if (musicFile != null) {
            MusicPlayer.playMusic(musicFile);
        }

        JLabel label = new JLabel("Main Menu");
        frame.getContentPane().add(label);
        frame.setSize(1366, 768);

        final BufferedImage backgroundImage;
        try {
            backgroundImage = ImageIO.read(new File("images/MMenu/SynShfTitle2.png"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };

        panel.setLayout(null);
        panel.setBounds(0, 0, 1366, 768);


        JButton startButton = createImageButton("", "images/MMenu/PLAY1.png", "images/MMenu/PLAY2.png", "images/MMenu/PLAY3.png");
        startButton.setBounds(603, 399, 160, 50);
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                DifficultySelect.currentState = GameState.DIFFICULTY_SELECT;
                DifficultySelect.updateGUI(frame);
            }
        });
        panel.add(startButton);

        JButton H2PButton = createImageButton("", "images/MMenu/H2P1.png", "images/MMenu/H2P2.png", "images/MMenu/H2P3.png");
        H2PButton.setBounds(552, 450, 262, 50);
        H2PButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                howToPlay.currentState = GameState.HOW_TO_PLAY;
                howToPlay.updateGUI(frame);
            }
        });
        panel.add(H2PButton);

        JButton customWordButton = createImageButton("", "images/MMenu/ACW1.png", "images/MMenu/ACW2.png", "images/MMenu/ACW3.png");
        customWordButton.setBounds(515, 502, 336, 50);
        customWordButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                addCustomWord.currentState = GameState.CUSTOM_WORD;
                addCustomWord.updateGUI(frame);
            }
        });
        panel.add(customWordButton);

        JButton highScoresButton = createImageButton("", "images/MMenu/HS1.png", "images/MMenu/HS2.png", "images/MMenu/HS3.png");
        highScoresButton.setBounds(552, 554, 262, 50);
        highScoresButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                highScore.currentState = GameState.HIGH_SCORES;
                highScore.updateGUI(frame);
            }
        });
        panel.add(highScoresButton);

        JButton quitButton = createImageButton("", "images/MMenu/Q1.png", "images/MMenu/Q2.png", "images/MMenu/Q3.png");
        quitButton.setBounds(603, 606, 160, 50);
        quitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                System.exit(0);
            }
        });
        panel.add(quitButton);

        frame.add(panel);

        frame.getContentPane().revalidate();
        frame.getContentPane().repaint();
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