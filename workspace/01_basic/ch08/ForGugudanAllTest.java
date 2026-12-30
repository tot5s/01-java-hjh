package ch08;

//2~9eks cnffur
public class ForGugudanAllTest {
    public static void main(String[] args){
        gugudan();
    }

    static void gugudan() {
        for(int i = 1; i <= 9; i++) {
            for(int k = 2; k <= 9; k ++) {
                System.out.printf("%d x %d = %d\t", k, i, k*i);
            }
            System.out.println();

        }
    }
}
