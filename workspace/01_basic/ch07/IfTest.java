package ch07;

import java.util.Scanner;

public class IfTest {
    public static void  main(String[] args) {
        // 입력한 숫자가 3의 배수일경우 "3의 배수입니다" 출력
        // 3의 배수가 안리 경우 홀수, 짝수 여부를 출력.

        Scanner scanner = new Scanner(System.in);


        System.out.println("숫자를 입력해 주세요. \n");
        int num = scanner.nextInt();
        // int num = 20;

        if(num % 3 == 0) {
            System.out.println("3의 배수입니다.");
        } else if(num % 2 == 0) {
            System.out.println("짝수 입니다.");
        } else {
            System.out.println("홀수 입니다.");
        }
    }
}
