package Arrays;

public class StringIterable {
    public static boolean palindrome(String str, int end, int start)
    {
        if(start>=end)
        {
            return true;
        }
        if(str.charAt(start) != str.charAt(end))
        {
          return false;
        }
        return  palindrome(str,end-1,start+1);
    }
    public static void main(String[] args) {
        String str="madam";
        System.out.println(str.length());
        boolean result= palindrome(str.toLowerCase(), str.length()-1, 0);
        System.out.println("is string palindrome:  "+result);
    }

}
