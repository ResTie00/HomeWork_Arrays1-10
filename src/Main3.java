import java.util.ArrayList;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> foods = new ArrayList<>();
        int count = 0;
        for (int i = 0; i < 5; i++) {
            foods.add(sc.nextLine());
        }
        for (String s : foods) {
            if(s.equals("Pizza") || s.equals("pizza")){
                count++;
            }
        }
        System.out.println(count);
    }
}
