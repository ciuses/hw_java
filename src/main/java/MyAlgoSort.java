import java.util.*;

public class MyAlgoSort {
    public static void main(String[] args) {

        int i, size, j, k;

        Scanner myInput = new Scanner(System.in);
        System.out.print("Веевиде размер масива: ");
        size = myInput.nextInt();
        ArrayList<Integer> myHugeList = new ArrayList<>();

        Random myRandom = new Random();

        for (i = 0; i < size; i++) {
            myHugeList.add(myRandom.nextInt());
        }

        System.out.println("До: " + myHugeList);
        System.out.println(myHugeList.size());

        // алгоритмы сортировки
        // https://tproger.ru/articles/algoritmy-sortirovki-na-java-s-primerami

//        for (j = 0; j < myHugeList.size() - 1; j++) {
//            for (k = 0; k < myHugeList.size() - j - 1; k++) {
//                if(myHugeList[k + 1] < myHugeList[k]) {
//                    double swap = myHugeList[k];
//                    myHugeList[k] = myHugeList[k + 1];
//                    myHugeList[k + 1] = swap;

        for (j = 0; j < myHugeList.size() - 1; j++) {
            for (k = 0; k < myHugeList.size() - j - 1; k++) {
                if(myHugeList.get(k + 1) < myHugeList.get(k)) {
                    int swap = myHugeList.get(k);
                    myHugeList.set(k, myHugeList.get(k + 1));
                    myHugeList.set(k + 1, swap);
                }
            }
        }

        System.out.println("После: " + myHugeList);

    }
}
