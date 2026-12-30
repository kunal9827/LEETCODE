class Solution {
    public int findMinDifference(List<String> timePoints) {
        List<Integer> arr = new ArrayList<>();
        for (String s : timePoints) {
            int h = Integer.parseInt(s.substring(0, 2));
            int m = Integer.parseInt(s.substring(3, 5));
            arr.add(h * 60 + m);
        }
        Collections.sort(arr);
        int ans = 1440;
        for (int i = 1; i < arr.size(); i++) {
            int diff = arr.get(i) - arr.get(i - 1);
            ans = Math.min(ans, diff);
        }
        int diff = 1440 - arr.get(arr.size() - 1) + arr.get(0);
        ans = Math.min(ans, diff);
        return ans;
    }
}