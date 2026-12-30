package ch08;

public class ForStarTest {
    public static void main(String[] args){
        star1();
        System.out.println();
        star2();
        System.out.println();
        star3();
        star4();
    }

    static void star1 () {
        //        *****
        //        *****
        //        *****
        //        *****
        //        *****

        for(int i = 1; i < 5; i++) {
            for(int j = 0; j < 5; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star2() {
        //        *
        //        **
        //        ***
        //        ****
        //        *****
        for (int i = 0; i < 5; i++) {
            for(int k = 0; k < i + 1; k++) {
                System.out.printf("*");
            }
            System.out.println();
        }
    }

    static void star3(){
        //*****
        //****
        //***
        //**
        //*
        for (int i=0; i<5; i++) {
            for (int k = 0; k < 5 - i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star4() {
        //    *
        //   **
        //  ***
        // ****
        //*****

        for (int i = 0; i<5; i++){
            for (int k = 0; k < 4 - i; k++) {
                System.out.print(" ");
            }
            for (int k = 0 ; k < i + 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }


    // 연습용으로 만들어보기
    static void starTree() {
        for(int i = 0; i < 12; i++) {

        }
    }
}
