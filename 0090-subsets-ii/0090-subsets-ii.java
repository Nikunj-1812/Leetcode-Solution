class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        HashSet<ArrayList<Integer>> set = new HashSet<>();
        Arrays.sort(nums);
        for(int i =0 ; i<(1 <<nums.length);i++){
            ArrayList<Integer> arr = new ArrayList<>();
            for(int j = 0;j<nums.length;j++){
                int a = nums.length - 1- j;
                if((i & (1 << a)) > 0){
                    arr.add(nums[j]);
                }
                set.add(arr);
            }
        }
        List<List<Integer>> rt = new ArrayList<>(set);
        return rt;

    }
}