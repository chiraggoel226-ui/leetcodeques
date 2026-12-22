
class Solution {
    public int maxFrequencyElements(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int maxFreq = 0;

        // Count frequency of each element
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            maxFreq = Math.max(maxFreq, map.get(num));
        }

        int ans = 0;

        // Sum frequencies of elements having maximum frequency
        for (int freq : map.values()) {
            if (freq == maxFreq) {
                ans += freq;
            }
        }

        return ans;
    }
}
