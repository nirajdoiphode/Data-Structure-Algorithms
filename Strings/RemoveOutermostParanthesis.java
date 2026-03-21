package Strings;

public class RemoveOutermostParanthesis {
    public static void main(String args[]){
        String str="()(()())(())";

        int count=0;
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==')')
            {
                count--;
            }
            if(count!=0)
            {
                ans.append(str.charAt(i));
            }
            if(str.charAt(i)=='(')
            {
                count++;
            }
        }

        System.out.println(ans);
    }



}
