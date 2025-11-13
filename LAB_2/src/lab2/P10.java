package lab2;

import java.io.*;
public class P10 {
    public static void main(String[] args) throws IOException {
        BufferedReader buf = new BufferedReader(new InputStreamReader(System.in));
        String str;
        int num;
        
        System.out.print("請輸入整數：");
        str = buf.readLine();
        num = Integer.parseInt(str);
        
        if (num == 1) {
            System.out.println("您輸入的數字是1");
        } else {
            System.out.println("選擇的是1以外的數");
        }
    }
}