class Solution {
    public int[] getConcatenation(int[] nums) {
        int [] num = new int[nums.length*2];
        int n = nums.length;
        for(int i=0;i<nums.length;i++){
            num[i]=nums[i];
            num[n+i]=nums[i];
        }
     
        return num;
    }
}