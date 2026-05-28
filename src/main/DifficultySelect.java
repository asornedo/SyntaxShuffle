package main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class DifficultySelect {

    public static GameState currentState = GameState.DIFFICULTY_SELECT;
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

        JButton easyButton = createImageButton("", "images/DIFF/EASY1.png", "images/DIFF/EASY2.png", "images/DIFF/EASY3.png");
        easyButton.setBounds(100, 140, 452, 136);
        easyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                Game.difficulty = "easy";
                Game.setLives(5);
                Game.currentState = GameState.GAME;
                Game.updateGUI(frame);
            }
        });
        frame.add(easyButton);

        JButton mediumButton = createImageButton("", "images/DIFF/MED1.png", "images/DIFF/MED2.png", "images/DIFF/MED3.png");
        mediumButton.setBounds(100, 255, 452, 160);
        mediumButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                Game.difficulty = "medium";
                Game.setLives(3);
                Game.currentState = GameState.GAME;
                Game.updateGUI(frame);
            }
        });
        frame.add(mediumButton);

        JButton hardButton = createImageButton("", "images/DIFF/HARD1.png", "images/DIFF/HARD2.png", "images/DIFF/HARD3.png");
        hardButton.setBounds(100, 420, 439, 230);
        hardButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                Game.difficulty = "hard";
                Game.setLives(1);
                Game.currentState = GameState.GAME;
                Game.updateGUI(frame);
            }
        });

        frame.add(hardButton);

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
            backgroundImage2 = ImageIO.read(new File("images/DIFF/DiffSelMain.png"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }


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