import java.util.*;

public class MyAlgoSort {
    public static void main(String[] args) {
        double i, size;

        Scanner myinput = new Scanner(System.in);
        System.out.print("Веевиде размер масива: ");
        size = myinput.nextDouble();
        List<Double> myHugeList = new ArrayList<Double>();

        Random myRandom = new Random();

        for (i = 0; i <= size; i++) {
            myHugeList.add(myRandom.nextDouble());
        }

        System.out.println(myHugeList);
        System.out.println(myHugeList.size());

        // алгоритмы сортировки
        // https://tproger.ru/articles/algoritmy-sortirovki-na-java-s-primerami




    }
}
