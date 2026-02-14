package util;

import java.io.*;
import java.util.*;

public class FileManager {

    public static void write(String file, String line) {
        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(line + "\n");
        } catch (IOException e) {
            System.out.println("Erreur fichier.");
        }
    }

    public static List<String> read(String file) {
        List<String> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String l;
            while ((l = br.readLine()) != null)
                list.add(l);
        } catch (IOException e) {
            System.out.println("Erreur lecture fichier.");
        }
        return list;
    }
}
