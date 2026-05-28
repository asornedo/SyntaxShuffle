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
import java.util.List;
import java.util.Random;
import java.util.Collections;
import java.util.stream.Collectors;


public class Game {

   public static int lives;
    private static int score = 0;
    public static GameState currentState = GameState.GAME;
    private static String scrambledWord;
    private static String originalWord;
    private static String hint;
    private static JLabel livesLabel;
    public static String difficulty;
    public static Timer timer;
    private static JLabel timerLabel;

    public static int getScore() {
        return score;
    }


    public static void setLives(int lives) {
        Game.lives = lives;
    }



    public static void updateGUI(JFrame frame) {
        frame.getContentPane().removeAll();
        frame.repaint();
        frame.setSize(1366, 768);
        frame.setLayout(null);

        if (timer != null) {
            timer.stop();
        }


        MusicPlayer.stopMusic();

        File musicFile = MusicPlayer.getRandomMusicFile("sounds/MSFX");
        if (musicFile != null) {
            MusicPlayer.playMusic(musicFile);
        }

        timerLabel = new JLabel();
        timerLabel.setBounds(1150, 60, 100, 50);
        timerLabel.setForeground(Color.WHITE);
        timerLabel.setFont(new Font("Impact", Font.ITALIC, 40));
        frame.add(timerLabel);

        loadScrambledWordAndHint();

        JLabel scrambledWordLabel = new JLabel("<html><p>"  + scrambledWord);
        scrambledWordLabel.setBounds(0, 80, 1366, 384);
        scrambledWordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        scrambledWordLabel.setVerticalAlignment(SwingConstants.CENTER);
        scrambledWordLabel.setForeground(Color.WHITE);
        scrambledWordLabel.setFont(new Font("Impact", Font.ITALIC, 60));
        frame.add(scrambledWordLabel);

        JLabel hintLabel = new JLabel("<html><p>" + hint );
        hintLabel.setBounds(150, 570, 1000, 50);
        hintLabel.setForeground(Color.WHITE);
        hintLabel.setFont(new Font("Lucida Console", Font.PLAIN, 25));
        frame.add(hintLabel);


        JLabel hintTopLabel = new JLabel("Hint:");
        hintTopLabel.setBounds(150, 520, 400, 50);
        hintTopLabel.setForeground(Color.WHITE);
        hintTopLabel.setFont(new Font("Lucida Console", Font.BOLD, 30));
        frame.add(hintTopLabel);

        if (difficulty.equals("medium")) {
            timer = new Timer(1000, new ActionListener() {
                int timeLeft = 60;

                @Override
                public void actionPerformed(ActionEvent e) {
                    if (timeLeft > 0) {
                        timeLeft--;
                        timerLabel.setText("" + timeLeft);
                    } else {

                        lives--;
                        updateLivesLabel();
                        if (lives < 0) {
                            currentState = GameState.GAME_OVER;
                            GameOver.updateGUI(frame);
                            timer.stop();
                        } else {
                            loadScrambledWordAndHint();
                            updateGUI(frame);
                            timeLeft = 60;
                        }
                    }
                }
            });
            timer.start();
        } else if (difficulty.equals("hard")) {
            timer = new Timer(1000, new ActionListener() {
                int timeLeft = 30; // 30 seconds

                @Override
                public void actionPerformed(ActionEvent e) {
                    if (timeLeft > 0) {
                        timeLeft--;
                        timerLabel.setText("" + timeLeft);
                    } else {
                        lives--;
                        updateLivesLabel();
                        if (lives < 0) {
                            currentState = GameState.GAME_OVER;
                            GameOver.updateGUI(frame);
                            timer.stop();
                        } else {
                            loadScrambledWordAndHint();
                            updateGUI(frame);
                            timeLeft = 30;
                        }
                    }
                }
            });
            timer.start();
        }
        
        JTextField guessField = new JTextField();
        guessField.setBounds(200, 370, 950, 80);
        guessField.setFont(new Font("Impact", Font.PLAIN, 30));
        guessField.addActionListener(e -> {
            MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
            String userInput = guessField.getText();
            String correctWord = originalWord;

            boolean isCorrect = WordChecker.checkWord(userInput, correctWord);

            if (isCorrect) {
                score++;
                loadScrambledWordAndHint();
                updateGUI(frame);
            } else {
                lives--;
                updateLivesLabel();
                JOptionPane.showMessageDialog(frame, "Incorrect answer. Try again.", "Incorrect", JOptionPane.ERROR_MESSAGE);
                if (lives < 0) {
                    currentState = GameState.GAME_OVER;
                    GameOver.updateGUI(frame);
                }else {
                    if (musicFile != null) {
                        MusicPlayer.playMusic(musicFile);
                    }
                }
            }
        });
        frame.add(guessField);

        JLabel scoreLabel = new JLabel("Score: " + score);
        scoreLabel.setBounds(10, 10, 200, 50);
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(new Font("Impact", Font.PLAIN, 25));
        frame.add(scoreLabel);

        livesLabel = new JLabel("Lives: " + lives);
        livesLabel.setBounds(10, 60, 200, 50);
        livesLabel.setForeground(Color.WHITE);
        livesLabel.setFont(new Font("Impact", Font.PLAIN, 25));
        frame.add(livesLabel);

        BufferedImage backgroundImage;
        try {
            backgroundImage = ImageIO.read(new File("images/Gamescreen.png"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }


        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, null);
            }
        };

        JButton submitButton = createImageButton("", "images/SUBMIT1.png", "images/SUBMIT2.png", "images/SUBMIT3.png");
        submitButton.setBounds(910, 460, 210, 60);
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userInput = guessField.getText();
                String correctWord = originalWord;

                boolean isCorrect = WordChecker.checkWord(userInput, correctWord);

                if (isCorrect) {
                    score++;
                    loadScrambledWordAndHint();
                    updateGUI(frame);
                } else {
                    lives--;
                    updateLivesLabel();
                    JOptionPane.showMessageDialog(frame, "Incorrect answer. Try again.", "Incorrect", JOptionPane.ERROR_MESSAGE);
                    if (lives < 0) {
                        currentState = GameState.GAME_OVER;
                        GameOver.updateGUI(frame);
                    }
                }
            }
        });
        frame.add(submitButton);

        panel.setBounds(0, 0, frame.getWidth(), frame.getHeight());


        frame.add(panel);

        frame.setVisible(true);
    }

    public static String scrambleWord(String input) {
        String[] words = input.split(" ");
        for (int i = 0; i < words.length; i++) {
            List<Character> characters = words[i].chars()
                    .mapToObj(c -> (char)c)
                    .collect(Collectors.toList());
            Collections.shuffle(characters);
            words[i] = characters.stream()
                    .map(c -> c.toString())
                    .collect(Collectors.joining());
        }
        return String.join(" ", words);
    }
    public static void updateLivesLabel() {
        livesLabel.setText("Lives: " + lives);
    }
    private static List<String> lines;

    private static void loadScrambledWordAndHint() {
        try {
            if (lines == null || lines.isEmpty()) {
                lines = Files.readAllLines(Paths.get("WordHint.txt"));
            }
            if (lines.isEmpty()) {
                currentState = GameState.GAME_OVER;
                return;
            }
            int randomIndex = new Random().nextInt(lines.size());
            String line = lines.get(randomIndex);
            lines.remove(randomIndex); // Remove the selected word from the list
            String[] parts = line.split(",");
            originalWord = parts[0]; // Store the original word before scrambling
            scrambledWord = scrambleWord(parts[0]);
            hint = parts[1];
        } catch (IOException e) {
            e.printStackTrace();
        }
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

