class Solution {
    public int maxDistinct(String s) {
        char[] charArray =  s.toCharArray();
        int frequency[] = new int[26];
        int sum = 0;
        for(char ch : charArray){
            if(frequency[ch-'a']<1){
                frequency[ch-'a']++;
                sum++;
            }
        }
        return sum;
        
    }
}