package h3;

import java.util.HashMap;
import java.util.Map;

public class H3_main {
    public static void main(String[] args) {
        int[] a = {6,7,8};
        int[] b = {5,4,3};
        int[] c = {8,6,7};
        int[] d = {3,4};
        int[] e = {9,6,3};
        int[] f = {9,7,5,3};
        int[] g = {5,7,3,9};

        System.out.println(compareArraysVal(a, b)); 
        System.out.println(compareArraysVal(a, c));
        System.out.println(compareArraysVal(a, d)); 
        System.out.println(compareArraysVal(a, e)); 
        System.out.println(compareArraysVal(f, g)); 
        System.out.println(compareArraysVal(new int[]{}, new int[]{})); 
    }

    public static boolean compareArraysVal(int[] a, int[] b) {
        if (a == null || b == null) return false; 
        if (a.length != b.length) return false;

        Map<Integer,Integer> freq = new HashMap<>();
        for (int x : a) freq.put(x, freq.getOrDefault(x, 0) + 1);
        for (int x : b) {
            Integer cnt = freq.get(x);
            if (cnt == null) return false;
            if (cnt == 1) freq.remove(x); else freq.put(x, cnt - 1);
        }
        return freq.isEmpty();
    }
}

