import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class MySimpleArrey {
    public static void main(String[] args) {
//        int size = 50;
        int size;
        Scanner myinput = new Scanner(System.in);
        System.out.print("Веевиде размер масива: ");
        size = myinput.nextInt();
        int[] mynum = new int[size];
        System.out.println("Длинна: " + mynum.length);
        /* первый способ */
//        for (int i = 0; i < mynum.length; i++) {
//            mynum[i] = (int) Math.round((Math.random() * size));
////            System.out.println(mynum[i]);

            /* второй способ */
        Random myrandom = new Random();
        for (int j = 0; j < mynum.length; j++) {
            mynum[j] = myrandom.nextInt();
        }
        System.out.println(Arrays.toString(mynum));
        System.out.println(Arrays.stream(mynum).max().getAsInt());
        System.out.println(Arrays.stream(mynum).min().getAsInt());
        System.out.println(Arrays.stream(mynum).average().getAsDouble());
        System.out.println(Arrays.stream(mynum).sum());
    }
}
