package ch05;

public class TypeCastingTest {

    public static void main(String[] args) {
        int a = 2100000000;
        double b = a; //자동 형 변환이 작동
        System.out.println(a + " -> " + b);

        double pi = 3.14;
        int p = (int) pi; // 명시적 형 변환이 필요
        System.out.println(pi + " -> " + p);

    }
}
