package SWEA.D2_D3;

import java.io.*;
import java.util.*;

public class SWEA20955 {
    static int t;
    static String s, e;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++){
            s = br.readLine();
            e = br.readLine();

            StringBuilder cur = new StringBuilder(e);
            for (int i = e.length() - 1; i > 0; i--){
                if (cur.charAt(i) == 'X'){
                    cur.deleteCharAt(i);
                } else {
                    cur.deleteCharAt(i);
                    cur.reverse();
                }
                if (cur.length() == s.length()){
                    if (cur.toString().equals(s)){
                        System.out.println("#" + tc + " Yes");
                    } else {
                        System.out.println("#" + tc + " No");
                    }
                    break;
                }
            }
        }
    }
}
