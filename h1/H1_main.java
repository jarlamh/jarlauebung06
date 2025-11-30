package h1;

import java.util.Arrays;

public class H1_main {
    public static void main(String[] args) {
        int[] a = {5,6,7,8};
        int[] b = {4,3,2,1};
        int[] c = {8,7,6,5};
        int[] d = {4,3,2,2};

        System.out.println(isMirrorArray(a, b)); 
        System.out.println(isMirrorArray(a, c)); 
        System.out.println(isMirrorArray(a, d)); 
        System.out.println(isMirrorArray(new int[]{}, new int[]{})); 
    }

    public static boolean isMirrorArray(int[] a, int[] b) {
        if (a == null || b == null) return false; 
        if (a.length != b.length) return false;
        int n = a.length;
        for (int i = 0; i < n; i++) {
            if (a[i] != b[n - 1 - i]) return false;
        }
        return true;
    }
}

