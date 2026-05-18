package test5_18;

public class test1 {

    public static int romanToInt(String s) {
        int[] values = new int[256];
        values['I'] = 1;
        values['V'] = 5;
        values['X'] = 10;
        values['L'] = 50;
        values['C'] = 100;
        values['D'] = 500;
        values['M'] = 1000;

        int res = 0;
        int len = s.length();

        for (int i = 0; i < len; i++) {
            int current = values[s.charAt(i)];
            if (i < len - 1 && current < values[s.charAt(i + 1)]) {
                res -= current;
            } else {
                res += current;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        String s = "XXXIX";
        int a = romanToInt(s);
        System.out.println(a);
    }
}
