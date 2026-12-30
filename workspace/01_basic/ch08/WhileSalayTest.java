package ch08;

// 첫달에 1원을 받고 매달 두배씩 받을 때
// 몇달이 지나야 급여가 1억을 넘기는가?
public class WhileSalayTest {
    public static void main(String[] args) {
        int month = 1; //근무 달
        int salary = 1; //월급

        while(salary < 100_000_000) {
            salary *= 2;
            month++;
        }

        System.out.println(month + "달의 급여: " + salary);

    }
}
