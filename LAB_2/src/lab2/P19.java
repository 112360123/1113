package lab2;
import java.io.*;
public class P19 {
	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        
        System.out.println("請問你是男生嗎?");
        System.out.println("請輸入Y或N");
        
        String str = br.readLine();
        char letter = str.charAt(0);
        if(letter == 'Y'||letter == 'y')
        {
        	System.out.println("你是男生啊!");
        }
        else if(letter == 'N'||letter == 'n')
        {
        	System.out.println("你是女生啊!");
        }
        else 
        {
        	System.out.print("請輸入Y或N");
        }
        }
    
}
