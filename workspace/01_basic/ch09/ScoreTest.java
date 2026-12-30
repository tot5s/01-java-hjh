package ch09;

// 국어, 영어, 수학 점수를 이용해서 총점과 평균을 계산하시오.

public class ScoreTest {
    public static void main(String[] args) {
        int haruKor = 100;
        int haruEng = 90;
        int haruMath = 85;

        int namuKor = 90;
        int namuEng = 80;
        int namuMath = 75;

        // 각 학생의 총점과 평균을 출력
        int haruTotal = haruKor + haruEng + haruMath;
        double haruAvg = haruTotal / 3.0;

//        haruAvg = Math.round(haruAvg);
        haruAvg = Math.round(haruAvg * 10) /10.0;

        System.out.println("하루의 총점: " + haruTotal);
        System.out.println("하루의 평균: " + haruAvg);

        int namuTotal = namuKor + namuEng + namuMath;
        double namuAvg = (double) namuTotal / 3;
        System.out.println("나무의 총점: " + namuTotal);
        System.out.println("나무의 평균: " + namuAvg);



        // 반 총점과 평균 출력
        int totalSum = haruTotal + namuTotal;
        double totalAvg = Math.round(totalSum / (3 * 2.0));

        System.out.println("전체 총점: " + totalSum);
        System.out.println("전체 평균: " + totalAvg);
    }
}
