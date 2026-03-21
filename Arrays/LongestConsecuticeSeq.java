package Arrays;

import java.io.Closeable;
import java.util.HashSet;

public class LongestConsecuticeSeq {
    public static void main(String[] args) {
        int[] arr = {100, 1, 101, 7, 8, 92, 103, 3, 4, 5, 6};
        int longest = 1;
        HashSet<Integer> st = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            st.add(arr[i]);
        }
        for (int i : st) {
            int count = 1;
            int x = i;
            if (!st.contains(i - 1)) {
                while (st.contains(x + 1)) {
                    x = x + 1;
                    count++;
                }

            }
            longest = Math.max(longest, count);
        }
        System.out.println(longest);
    }
}
