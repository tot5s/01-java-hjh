package ch07;


// 입력받은 월(month)의 마지막 날짜를 출력 (윤달은 계산하지 않음)
public class IfLastDayText {
    public static void main(String[] args) {
        int month = 4;

//        if(month <= 7) {
//            if(month == 2) {
//                System.out.println(month + "월의 마지막 날은 28일 입니다.");
//            } else if ((month & 2) == 0) {
//                System.out.println(month + "월의 마지막 날은 30일 입니다.");
//            } else {
//                System.out.println(month + "월의 마지막 날은 31일 입니다.");
//            }
//        } else {
//            if(month % 2 == 0) {
//                System.out.println(month + "월의 마지막 날은 31일 입니다.");
//            } else {
//                System.out.println(month + "월의 마ㅣ막 날은 30일 입니다.");
//            }
//        }

        if(month == 2) {
            System.out.println(month + "월의 마지막 날은 28일 입니다.");
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        } else {
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }
    }
}
