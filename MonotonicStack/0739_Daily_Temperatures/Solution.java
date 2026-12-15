class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        int[] pending = new int[n];
        int size = 0;
        for (int day = 0; day < n; day++) {
            while (size > 0 && temperatures[day] > temperatures[pending[size - 1]]) {
                int earlier = pending[--size];
                answer[earlier] = day - earlier;
            }
            pending[size++] = day;
        }
        return answer;
    }
}
