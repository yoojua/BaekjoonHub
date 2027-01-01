class Solution {
    public int[] solution(int money) {
    int price = 5500;
    int drink = money / price;
    int change = money % price;
        
    return new int[]{drink, change};
    }
}