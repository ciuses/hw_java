import java.util.*;

public class MyAlgoSort {
    public static void main(String[] args) {

        int i, j, k, size;

        Scanner myInput = new Scanner(System.in);
        System.out.print("Веевиде размер масива: ");
        size = myInput.nextInt();
        ArrayList<Double> myHugeList = new ArrayList<>();

        Random myRandom = new Random();

        for (i = 0; i < size; i++) {
            myHugeList.add(myRandom.nextDouble());
        }

        System.out.println("До: " + myHugeList);
//        System.out.println(myHugeList.size());

        for (j = 0; j < myHugeList.size() - 1; j++) {
            for (k = 0; k < myHugeList.size() - j - 1; k++) {
                if (myHugeList.get(k + 1) < myHugeList.get(k)) {
                    Double swap = myHugeList.get(k);
                    myHugeList.set(k, myHugeList.get(k + 1));
                    myHugeList.set(k + 1, swap);
                }
            }
        }

        System.out.println("После: " + myHugeList);

    }
}
