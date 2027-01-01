class Solution {
    public int solution(int slice, int n) {
        return (n + slice - 1) / slice;
        // -1: 나누어 떨어질 때 초과되지 않게
    }
}