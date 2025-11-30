package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
        int[] a = {4,6,8};
        int[] b = {9,5,1};
        int[] c = {4,6,8};
        int[] d = {6,7};
        int[] e = {4,3,2};

        System.out.println(compareArrays(a, b)); 
        System.out.println(compareArrays(a, c)); 
        System.out.println(compareArrays(a, d)); 
        System.out.println(compareArrays(a, e)); 
        System.out.println(compareArrays(new int[]{}, new int[]{})); 
    }

    public static boolean compareArrays(int[] a, int[] b) {
        if (a == null || b == null) return false; 
        return Arrays.equals(a, b);
    }
}

