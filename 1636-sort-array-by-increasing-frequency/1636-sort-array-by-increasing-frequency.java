class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        Integer[] arr = new Integer[nums.length];
        for(int i =0;i<nums.length;i++){
            arr[i] = nums[i];
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        Arrays.sort(arr,(a,b)->{
            int freqa = map.get(a);
            int freqb = map.get(b);
            if(freqa != freqb){
                return freqa - freqb;
            }
            return b - a;

        });
        for(int i = 0;i<nums.length;i++){
            nums[i] = arr[i];
        }
        return nums;
    }
}