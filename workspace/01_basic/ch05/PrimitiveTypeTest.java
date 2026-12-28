package ch05;

public class PrimitiveTypeTest {
    public static  void main(String[] args) {
        int age;
        age = 25;
        System.out.println(age); // console 로 출력
        age = 30; // age의 값 재할당
        System.out.println(age);


        int score= 100; // 변수 선언과 동시에 값 할당
        System.out.println(score); // sout으로 단축키 사용

        byte b = 127;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int num = 100000000;
        System.out.println(num);

        long bigNum = 10000000000l; // long의 끝자리에 L,l 쓰기
        System.out.println(bigNum);

        double pi = 3.1415926535;
        System.out.println(pi);
        // ex) 반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(pi * 5 * 5);

        // ex) 반지름이 4인 원의 넓이를 계산해서 출력
        System.out.println(pi * 4 * 4);

        float shortPi = 3.14f; //float 끝자리에 F,f 쓰기
        System.out.println(shortPi);

        boolean isGood = true;
        System.out.println(isGood);

        boolean isMan = false;
        System.out.println(isMan);

        char grade = 'A';
        System.out.println(grade);

        // 문자열을 사용할 땐 String 타입에 "" 문자열을 사용하여 표현
        String firstName = "멋쟁이";
        String lastName = "사자처럼";

        System.out.println(firstName);
        System.out.println(lastName);

        System.out.println(firstName  + " " + lastName);

        // final 상수 선언
        final  double PI = 3.145926535;
        System.out.println(PI *5 * 5);
//        PI = 3.14; // 상수는 재할당을 할 수 없음
        System.out.println(PI * 4 * 4);


    }
}
