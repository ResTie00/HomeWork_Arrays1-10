import java.util.ArrayList;
import java.util.Scanner;

public class CreatingClass {
    public static void createArray(ArrayList<String> strings, int size){
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < size; i++) {
            strings.add(sc.next());
        }
    }
}
