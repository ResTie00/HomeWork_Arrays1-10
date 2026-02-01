import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> colors = new ArrayList<>();
        int size = sc.nextInt();
        CreatingClass.createArray(colors, size);
        colors.replaceAll(s -> "Black");
        System.out.println(colors);
    }
}
