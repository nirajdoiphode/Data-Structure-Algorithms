package Strings;

import java.util.Arrays;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String str[]={"claub","clap","claove"};

        Arrays.sort(str);
        System.out.println(Arrays.toString(str));
        StringBuilder result=new StringBuilder();

        char[] first=str[0].toCharArray();
        char[] last=str[str.length-1].toCharArray();

        for(int i=0;i<first.length-1;i++)
        {
            if(first[i]!=last[i])
            {
                break;
            }
            else {
                result.append(first[i]);

            }
        }

        System.out.println(result);
    }
}
