class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int st = 0;
        int e = n-st-1;
        while(st<=e){
            if(s.charAt(st)==s.charAt(e)){
                return st;
            }
            st++;
            e--;
        }
        return -1;

    }
}