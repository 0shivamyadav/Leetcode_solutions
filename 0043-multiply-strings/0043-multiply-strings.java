class Solution {
    public String multiply(String a, String b) {
        int m = a.length(), n = b.length();
        int[] res = new int[m + n];
        for (int i = m - 1; i >= 0; i--)
            for (int j = n - 1; j >= 0; j--) {
                int p = (a.charAt(i)-'0') * (b.charAt(j)-'0') + res[i+j+1];
                res[i+j+1] = p % 10;
                res[i+j] += p / 10;
            }
        String s = "";
        for (int x : res) s += x;
        s = s.replaceFirst("^0+(?!$)", "");
        return s;
    }
}
