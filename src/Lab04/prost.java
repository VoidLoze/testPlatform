package Lab04;

import java.util.Scanner;

public class prost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String vagon = sc.nextLine().toLowerCase();
        double vagons = Double.parseDouble(sc.nextLine());
        double places = Double.parseDouble(sc.nextLine());
        if ((vagons >= 0) || (places >= 0)) {
            if (vagon.equals("compartment")) {
                System.out.println((vagons * places * 12) + '$');
            } else if (vagon.equals("second")) {
                System.out.println((vagons * places * 7.5) + '$');
            } else if (vagon.equals("econom")) {
                System.out.println((vagons * places * 5) + '$');
            } else {
                System.out.println("ERROR");
            }
        } else {
            System.out.println("ERROR");
        }
    }
}
