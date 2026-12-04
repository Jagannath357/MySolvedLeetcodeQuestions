class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> fr = new HashMap<>();
        for(char c : s.toCharArray()){
            if(fr.containsKey(c)){
                fr.put(c, fr.get(c) + 1);
            }else{
                fr.put(c, 1);
            }
        }
        boolean hasOdd = false;
        int evenSum = 0;
        for(int value : fr.values()){
            if(value % 2 == 0){
                evenSum += value;
            }
            else{
                evenSum += value - 1;
                hasOdd = true;
            }
        }
        return hasOdd ? evenSum + 1: evenSum;
    }
}