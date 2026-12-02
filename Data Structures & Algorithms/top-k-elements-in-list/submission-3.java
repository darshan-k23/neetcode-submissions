/*Using Bucket Sort
We group elements into buckets based on their frequency.
For Top K Frequent Elements:
1. Count frequency using HashMap.
2. Create buckets where the index represents frequency.
3. Put each number into its corresponding frequency bucket.
4. Traverse buckets from highest to lowest frequency.
5. Collect the first k elements.
Time Complexity: O(n)
*/
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        List<Integer>[] buckets = new List[n+1];
        for (int num : freq.keySet()) {
            int frequency = freq.get(num);
            if (buckets[frequency] == null) {
                buckets[frequency] = new ArrayList<>();
            }
            buckets[frequency].add(num);
        }
        int[] result = new int[k];
        int index = 0;
        for (int i = n; i >= 1 && index < k; i--) {
            if (buckets[i] != null) {
                for (int num : buckets[i]) {
                    result[index++] = num;
                    if (index == k) {
                        break;
                    }
                }
            }
        }
        return result;
    }
}