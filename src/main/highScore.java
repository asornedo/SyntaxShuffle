package main;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class highScore {
    public static GameState currentState = GameState.HIGH_SCORES;

    public static JFrame frame;
    private static String[] columnNames = {"Name", "Score"};
    private static JTable table = new JTable(new String[0][], columnNames);
    public static void updateGUI(JFrame frame) {

        frame.getContentPane().removeAll();
        frame.repaint();
        frame.setSize(1366, 768);


        frame.setLayout(null);

        File musicFile = MusicPlayer.getRandomMusicFile("sounds/MSFX");
        if (musicFile != null) {
            try {
                MusicPlayer.playMusic(musicFile);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("No music file found in 'sounds/MSFX'");
        }

        JLabel label = new JLabel("View Difficulty:");
        label.setBounds(100, 115, 200, 30);
        label.setForeground(java.awt.Color.WHITE);
        frame.add(label);

        String[] options = {"Easy", "Medium", "Hard"};
        JComboBox comboBox = new JComboBox(options);
        comboBox.setBounds(100, 140, 125, 40);
        comboBox.setBackground(Color.BLACK);
        comboBox.setForeground(Color.WHITE);
        comboBox.setBorder(new LineBorder(Color.CYAN, 2));
        comboBox.setFont(new Font("Impact", Font.ITALIC, 20));
        comboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MusicPlayer.playSound("sounds/SFX/90s-game-ui-5-185098.wav");
                List<String[]> highScores = new ArrayList<>();
                String selectedOption = (String) comboBox.getSelectedItem();
                try (BufferedReader reader = new BufferedReader(new FileReader("highscores_" + selectedOption + ".txt"))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        highScores.add(line.split(","));
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                }


                DefaultTableModel model = new DefaultTableModel(highScores.toArray(new String[0][]), columnNames);
                table.setModel(model);
            }
        });
        frame.add(comboBox);
        comboBox.setSelectedIndex(0);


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
            backgroundImage2 = ImageIO.read(new File("images/HS.png"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }


        table.setBounds(300, 140, 800, 400);
        table.setFont(new Font("Impact", Font.ITALIC, 20));
        table.setRowHeight(30);
        table.setGridColor(Color.WHITE);
        table.setBackground(Color.BLACK);
        table.setForeground(Color.WHITE);
        table.setFont(new Font("Impact", Font.ITALIC, 20));
        table.setShowGrid(true);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(300, 140, 800, 400);
        JTableHeader header = table.getTableHeader();
        header.setBackground(Color.BLACK);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Impact", Font.ITALIC, 20));


        JViewport viewport = new JViewport();
        viewport.setView(table);
        viewport.setBackground(Color.BLACK);


        scrollPane.setViewport(viewport);
        frame.add(scrollPane);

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
