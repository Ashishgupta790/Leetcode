class Solution {
    public int sumCounts(List<Integer> nums) {
        int totalsum = 0;
        int n = nums.size();

        for(int i = 0;i<n;i++){
            Set<Integer> de = new HashSet<>();

            for(int j = i; j< n;j++){
                de.add(nums.get(j));
                int count = de.size();
                totalsum += count*count;
            }
        }
           return totalsum;
    }
}