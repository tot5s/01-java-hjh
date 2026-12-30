package ch07;

public class SwitchSolve {
    public static void main(String[] args){
        // ADMIN일 경우 "관리자 권한" 출력
        // USER일 경우 "일반 사용자" 출력
        // 둘 다 아닐 경우 "권한 없을" 출력
        String role = "ADMIN"; // "ADMIN" 또는 "USER"

//        String str;
//          Switch Clasic 버전
//        switch (role) {
//            case "ADMIN" :
//                str = "관리자 권한";
//                break;
//            case "USER" :
//                str = "일반 사용자";
//                break;
//            default:
//                str = "권한 없음";
//                break;
//        }

        //        Switch Ex로 구현
        String str = switch (role) {
            case "ADMIN" -> "관리자 권한";
            case "USER" -> "일반 사용자";
            default -> "권한 없음";
        };

        System.out.println(str);


        // SUN, SAT 경우 "주말" 출력
        // MON, TUE, WED, THU, FRI "평일" 출력
        // 그 밖의 경우 "알 수 없음" 출력
        String day = "SUN"; // SUN, MON, TUE, WED, THU, FRI, SAT

//        String str2;
//        switch (day) {
//            case "SUN":
//            case "SAT":
//                str2 = "주말";
//                break;
//            case "MON":
//            case "TUE":
//            case "WED":
//            case "THU":
//            case "FRI":
//                str2 = "평일";
//                break;
//            default:
//                str2 = "알 수 없음";
//                break;
//        }
//
//        Switch Ex
        String str2 = switch (day) {
            case "SUN", "SAT" -> "주말";
            case "MON","TUE","WED","THU","FRI" -> "평일";
            default ->  "알수 없음";
        };
        System.out.println(str2);

        // 1이면 "하나"
        // 2이면 "둘"
        // 나머지는 "기타" 출력
        int number = 2; // 1 또는 2
//        String result;
//        switch (number) {
//            case 1:
//                result = "하나";
//                break;
//            case 2:
//                result = "둘";
//                break;
//            default:
//                result = "기타";
//                break;
//        }


        String result = switch (number) {
            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };


        System.out.println(result);
    }

}

