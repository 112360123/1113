package lab2;
import java.io.*;
public class P14 {
	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        
        System.out.print("請輸入一個整數：");
        
        int num = Integer.parseInt(br.readLine());
        
        switch (num) {
            case 1:
                System.out.println("輸入的是1");
                break;
            case 2:
                System.out.println("輸入的是2");
                break;
            default:
                System.out.println("請輸入1或2");
                break;
        }
    }
}
