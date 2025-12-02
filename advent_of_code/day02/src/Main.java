import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println(solve("input"));
        System.out.println(solve2("input"));
        System.out.println(solve2("testinput.txt"));
    }
    public static long solve(String datei)  {
        try {
            long sum = 0;
            Scanner input = new Scanner(new File(datei));
            String line = input.nextLine();
            String[] ids = line.split(",");
            for (String id : ids) {
                String[] test = id.split("-");
                for (long i = Long.parseLong(test[0]); i < Long.parseLong(test[1]); i++) {
                    if(String.valueOf(i).length() % 2 == 0) {
                        String asString = String.valueOf(i);
                        if (asString.substring(0, asString.length() / 2).equals(asString.substring(asString.length() / 2))) {
                            sum += i;
                        }
                    }
                }
            }
            return sum;
        } catch (FileNotFoundException e) {
            return 1;
        }
    }

    public static long solve2(String datei)  {
        try {
            long sum = 0;
            Scanner input = new Scanner(new File(datei));
            String line = input.nextLine();
            String[] ids = line.split(",");
            for (String id : ids) {
                String[] test = id.split("-");
                for (long i = Long.parseLong(test[0]); i <= Long.parseLong(test[1]); i++) {
                    ArrayList<Long> primfactors = primfactorzerlegung(String.valueOf(i).length());
                    boolean onlyonce = true;
                    for(Long primfactor : primfactors) {
                        if(onlyonce) {
                            String asString = String.valueOf(i);
                            ArrayList<String> substrings = new ArrayList<>();
                            for (long j = 0; j < asString.length() / primfactor; j++) {
                                substrings.add(asString.substring((int) (primfactor * j), (int) (primfactor * (j + 1))));
                            }
                            boolean allsame = true;
                            for (String substring : substrings) {
                                if (!substring.equals(substrings.getFirst())) {
                                    allsame = false;
                                }
                            }
                            if (allsame) {
                                sum += i;
                                onlyonce = false;
                            }
                        }
                    }
                }
            }
            return sum;
        } catch (FileNotFoundException e) {
            return 1;
        }

}

    public static ArrayList<Long> primfactorzerlegung(long n){
        ArrayList<Long> primfaktorzerlegung = new ArrayList<>();
        for (long i = 1; i <= n - 1; i++) {
            if (n % i == 0) {
                primfaktorzerlegung.add(i);
            }
        }
        return primfaktorzerlegung;
    }


}

