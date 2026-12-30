package ch08;

public class ForQuiz {
    public static void main(String[] args) {
        // 1~100 합계
        int sum = 0;
        for(int i = 1; i<= 100; i++) {
            System.out.println(sum + " + " + i + " = ");
            sum+=i;
            System.out.println(sum);
        }
        System.out.println(sum);

        int sum2 = 0;
        // 1~100 홀수 합계
        for(int i= 1; i<=100; i++) {
            if(i % 2 == 1) {
                System.out.println(sum2 + " + " + i + " = ");
                sum2 += 1;
                System.out.println(sum2);
            }
        }
        System.out.println(sum);

        // 1~100 짝수 합계

        int sum3 = 0;
        for (int i = 1; i <= 100; i++) {
            if(i % 2 == 0) {
                System.out.println(sum3 + " + " + i + " = ");
                sum3 += 1;
                System.out.println(sum3);
            }
        }
        System.out.println(sum3);
    }
}
