class Solution {
    public int firstMatchingIndex(String s) {
        int index = -1;
        int n = s.length()-1;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)==s.charAt(n) && i<=n){
                return i;
            }
            n--;
        }
        return index;
    }
}