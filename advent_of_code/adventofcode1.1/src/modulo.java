import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Scanner;

public class modulo {
    public static void main(String[] args){
        String datei = "src/input";
        int start = 50;
        int zeros = 0;
        try (Scanner sc = new Scanner(new File(datei))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String Richtung = line.substring(0,1);
                String Number = line.substring(1);
                int number = Integer.parseInt(Number);
                boolean zerostart = false;
                if(start == 0){
                    zerostart = true;
                }
                if (Richtung.equals("R")){
                    start += number;
                } else if (Richtung.equals("L")){
                    start -= number;
                } else{
                    throw new RuntimeException("Richtung nicht gefunden");
                }
                int rotated_around;
                if(start == 0){
                    rotated_around = 1;
                } else if (start < 0 && !zerostart){
                    rotated_around = start / 100 * -1 + 1;
                    start += 10000;
                } else if (start < 0){
                    rotated_around = start / 100 * -1;
                    start += 10000;
                }
                else{
                    rotated_around = start / 100;
                }
                start = start % 100;
                zeros += rotated_around;
            }
            System.out.println(zeros);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}