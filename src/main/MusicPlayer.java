package main;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class MusicPlayer {
    private static Clip clip;

    public static void playMusic(File musicFile) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(musicFile);
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception ex) {
            System.out.println("Error with playing sound.");
            ex.printStackTrace();
        }
    }

    public static void stopMusic() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }


    public static void playSound(String soundFilePath) {
        try {
            File soundFile = new File(soundFilePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip tempClip = AudioSystem.getClip();
            tempClip.open(audioStream);
            if (clip != null && clip.isRunning()) {
                clip.stop();
            }
            clip = tempClip;
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
    public static File getRandomMusicFile(String directoryPath) {
        try {
            Path dir = Paths.get(directoryPath);
            if (!Files.isDirectory(dir)) {
                System.out.println(directoryPath + " is not a directory.");
                return null;
            }

            List<File> musicFiles = Files.list(dir)
                    .filter(path -> path.toString().endsWith(".wav") || path.toString().endsWith(".mp3"))
                    .map(Path::toFile)
                    .collect(Collectors.toList());

            if (musicFiles.isEmpty()) {
                System.out.println("No music files found in " + directoryPath);
                return null;
            }

            Random random = new Random();
            return musicFiles.get(random.nextInt(musicFiles.size()));
        } catch (IOException e) {
            System.out.println("Error reading directory " + directoryPath);
            e.printStackTrace();
            return null;
        }
    }
}