package ch07;

// 입력받은 월의 마ㅣㅈ막 날짜를 출력
public class SwitchTest {
    public static void main (String[] args){

        int month = 4;

        switch (month) {
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "월의 마지막 날짜는 30일 입니다.");
                break;
            case 2:
                System.out.println(month + "월의 마지막 날짜는 28일 입니다.");
                break;
            default:
                System.out.println(month + "월의 마지막 날짜는 31일입니다.");
        }

    }
}
