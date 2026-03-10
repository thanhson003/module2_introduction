import java.util.Scanner;
public class money {
    public static void main(String[] args){
        double vnd = 26000;
        double usd;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số tiền USD: ");
        usd = scanner.nextDouble();
        double quydoi = usd * vnd;
        System.out.printf("VND = %.2f", quydoi);
    }
}
