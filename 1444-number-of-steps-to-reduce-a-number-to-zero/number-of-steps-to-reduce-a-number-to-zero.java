class Solution {
    public int numberOfSteps(int num) {
        int copy = num;
        int count =0;
        while(copy>0){
            if((copy&1)==0){
            copy = copy/2;
            count++;
            }else{
            copy = copy-1;
            count++;
            }
        }
        return count;
        
    }
}