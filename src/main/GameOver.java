package main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.*;

public class GameOver {
    public static GameState currentState = GameState.GAME_OVER;
    public static JFrame frame;

    public static void updateGUI(JFrame frame) {
        frame.getContentPane().removeAll();
        frame.repaint();
        frame.setSize(1366, 768);
        frame.setLayout(null);

        MusicPlayer.playSound("sounds/SFX/game-fx-9-40197.wav");

        MusicPlayer.stopMusic();

        File musicFile = MusicPlayer.getRandomMusicFile("sounds/MSFX");
        if (musicFile != null) {
            MusicPlayer.playMusic(musicFile);
        }

        JLabel scoreLabel = new JLabel("Your Score: " + Game.getScore());
        scoreLabel.setBounds(580, 450, 200,40);
        scoreLabel.setFont(new Font("Impact", Font.PLAIN, 30));
        scoreLabel.setForeground(Color.WHITE);
        frame.add(scoreLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(200, 550, 950, 40);
        nameField.setFont(new Font("Impact", Font.PLAIN, 30));
        frame.add(nameField);

        JLabel nameLabel = new JLabel("Enter Player Name:");
        nameLabel.setBounds(200, 510, 950, 40);
        nameLabel.setFont(new Font("Impact", Font.PLAIN, 30));
        nameLabel.setForeground(Color.WHITE);
        frame.add(nameLabel);

        int buttonWidth = 352;
        int buttonHeight = 60;
        int buttonX = (frame.getWidth() - buttonWidth) / 2;
        int buttonY = 600;

        JButton menuButton = createImageButton("", "images/MNMNU1.png", "images/MNMNU2.png", "images/MNMNU3.png");
        menuButton.setBounds(buttonX, buttonY, buttonWidth, buttonHeight);
        menuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");

                String playerName = nameField.getText();


                int playerScore = WordChecker.getScore();


                String difficultyLevel = Game.difficulty;


                String highScoreFile;
                switch (difficultyLevel) {
                    case "easy":
                        highScoreFile = "highscores_Easy.txt";
                        break;
                    case "medium":
                        highScoreFile = "highscores_Medium.txt";
                        break;
                    case "hard":
                        highScoreFile = "highscores_Hard.txt";
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid difficulty level: " + difficultyLevel);
                }

                try {

                    File file = new File(highScoreFile);
                    if (!file.exists()) {
                        file.createNewFile();
                    }


                    try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(highScoreFile, true)))) {
                        out.println(playerName + ", " + playerScore + "\n");
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                } finally {

                    MainMenu.currentState = GameState.MAIN_MENU;
                    MainMenu.updateGUI(frame);
                }
            }
        });
        frame.add(menuButton);

        final BufferedImage backgroundImage2;
        try {
            backgroundImage2 = ImageIO.read(new File("images/Gameover.png"));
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

