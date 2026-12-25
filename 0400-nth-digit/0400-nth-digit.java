class Solution {
public int findNthDigit(int n) {
    long num = 1;
    long count = 9;
    long start = 1;
    while (n > num * count) {
        n -= num * count;
        num++;
        count *= 10;
        start *= 10;
    }
    long number = start + (n - 1) / num;
    int digit = (int)((number / Math.pow(10, num - 1 - (n - 1) % num)) % 10);
    return digit;
    }
}