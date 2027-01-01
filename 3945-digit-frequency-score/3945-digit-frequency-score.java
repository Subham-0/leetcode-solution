class Solution {
    public int digitFrequencyScore(int n) {
        int fre[] = new int[10];
        if (n == 0) {
            fre[0] = 1;
        } else {
            while (n > 0) {
                int digit = n % 10;
                fre[digit]++;
                n /= 10;
            }
        }
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += (i * fre[i]);
        }
        return sum;

    }
}