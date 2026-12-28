class Solution {
public String convertToTitle(int cn) {
    String ans = "";
    while (cn > 0) {
        cn--;
        int n = cn % 26;
        char ch = (char)('A' + n);
        ans = ch + ans;
        cn = cn / 26;
    }
    return ans;
}

}