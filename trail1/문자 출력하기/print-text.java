import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        char ch = new Scanner(System.in).next().charAt(0);
        for(int i=0; i<8; i++) {
            System.out.print(ch);
        }
    }
}