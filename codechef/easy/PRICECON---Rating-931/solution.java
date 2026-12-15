import java.util.Scanner;
class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0) {
            int N = sc.nextInt();
            int K = sc.nextInt();
            int loss = 0;
            for(int i = 0; i < N; i++) {
                int P = sc.nextInt();
                if(P > K) {
                    loss += P - K;
                }
            }
            System.out.println(loss);
        }
    }
}