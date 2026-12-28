class Solution {
    public int minOperations(int[] nums, int k) {
        int finalxor = 0;
        for(int n :nums){
            finalxor = finalxor ^ n;
        }
        int ct = 0;
        while(k>0 || finalxor > 0){
             if ((k % 2) != (finalxor % 2)) {
                ct++;
            }
            k/=2;
            finalxor/=2;
        }
        return ct;
    }
}