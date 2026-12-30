class Solution {
    public int numSteps(String s) {
        int st = 0, cry = 0;
        for(int i = s.length()-1;i>0;i--){
            if((s.charAt(i) & 1) + cry == 1){
                st += 2;
                cry = 1;
            }else{
                st += 1;
            }
        }
        return st + cry;
    }
}