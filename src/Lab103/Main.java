package Lab103;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        try {
            Box box = new Box(Double.parseDouble(sc.next()), Double.parseDouble(sc.next()), Double.parseDouble(sc.next()));

            System.out.println("Surface area - " + decimalFormat.format(box.calculateSurfaceArea()));
            System.out.println("Surface Lateral area - " + decimalFormat.format(box.calculateLateralSurfaceArea()));
            System.out.println("Volume - " + decimalFormat.format(box.calculateVolume()));
        } catch (NumberFormatException ex) {
            System.out.println(ex.fillInStackTrace());
        }

    }
}
