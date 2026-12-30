package ch08;

// 첫다레 1원을 받고 매달 두배씩 ㅏㅂㄷ을 때
// 3년째 되는 달에는 얼마를 받는가?
public class ForSalaryTest {
    public static void main(String[] args) {
        long salary = 1;

        for(int month = 1; month < 36; month++){
            salary *= 2;
        }

        System.out.println("3년쨰의 급여: " + salary + "원");

    }
}
