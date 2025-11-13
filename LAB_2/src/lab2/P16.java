package lab2;
import java.io.*;
public class P16 {
	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        
        System.out.print("請輸入a或b：");
        
        String str = br.readLine();
        char letter = str.charAt(0);
        switch (letter) {
            case 1:
                System.out.println("輸入的是a");
                break;
            case 2:
                System.out.println("輸入的是b");
                break;
            default:
                System.out.println("請輸入a或b");
                break;
        }
    }
}
