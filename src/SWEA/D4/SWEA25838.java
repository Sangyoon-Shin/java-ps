package SWEA.D4;

import java.io.*;
import java.util.*;

public class SWEA25838 {
    static int t, n;
    static String s;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        t = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= t; tc++){
            n = Integer.parseInt(br.readLine());
            s = br.readLine();

            char[] st = new char[n];
            int top = 0;

            for (int i = 0; i < n; i++){
                st[top] = s.charAt(i);
                top++;

                if (top >= 3){
                    if (st[top - 3] == 'f' && st[top - 2] == 'o' && st[top - 1] == 'x'){
                        top -= 3;
                    }
                }
            }
            System.out.println(top);
        }
    }
}
