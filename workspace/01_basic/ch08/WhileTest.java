package ch08;

// 1부터 5까지의 합계를 구하시요
public class WhileTest {
    public static void main(String[] args) {

        int num = 5;
        int i = 1;
        int sum = 0;

        while (i <= 5) {
//            System.out.println("i : " + i + ", sum : " + sum);
            sum += i;
            i++;
        }

        System.out.println("1부터" + num + "까지의 합계: " + sum);
    }
}
