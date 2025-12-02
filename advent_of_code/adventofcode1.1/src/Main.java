import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        String datei = "src/input";
        int start = 50;
        int zeros = 0;
        try (Scanner sc = new Scanner(new File(datei))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String Richtung = line.substring(0,1);
                String Number = line.substring(1);
                int number = Integer.parseInt(Number);
                if (Richtung.equals("R")){
                    start += number;
                } else if (Richtung.equals("L")){
                    start -= number;
                } else{
                    throw new RuntimeException("Richtung nicht gefunden");
                }
                if (start < 0){
                    start += 10000;
                }
                start = start % 100;
                if (start == 0){
                    zeros ++;
                }
            }
            System.out.println(zeros);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}