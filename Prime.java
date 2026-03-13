public class Prime {
    public static void main(String[] args) {
        for (int num = 0; num <= 100; num++) {
            for (int i = 2; i <= num; i++) {
                if (i == num){
                    System.out.println(num);
                }
                if (num % i == 0) {
                    break;
                }
            }
        }
    }
}
