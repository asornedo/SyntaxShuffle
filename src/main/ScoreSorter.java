package main;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ScoreSorter {

    public void sortScores(String filename) {
        List<String[]> scores = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                scores.add(line.split(","));
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }


        Collections.sort(scores, new Comparator<String[]>() {
            @Override
            public int compare(String[] o1, String[] o2) {
                return Integer.compare(Integer.parseInt(o2[1]), Integer.parseInt(o1[1]));
            }
        });


        try (PrintWriter writer = new PrintWriter(new File(filename))) {
            for (String[] score : scores) {
                writer.println(score[0] + "," + score[1]);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}