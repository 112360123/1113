package lab2;
import java.io.*;
public class P21 {
	public static void main(String[] args) throws IOException {
        
        
        System.out.println("請問要選哪個路線?");        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        int res = Integer.parseInt(str);
        char ans = (res == 1)?'A':'B';
        System.out.print("選擇了"+ans+"路線");
        }
}
