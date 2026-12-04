class Solution {
    public int firstMatchingIndex(String s) {
        for(int i = 0;i< s.length();i++){
            char start = s.charAt(i);
            char end = s.charAt(s.length() - i -1);

            if(start == end){
                return i;
            }
        }
        return -1;
    }
}