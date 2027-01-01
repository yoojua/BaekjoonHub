function solution(my_string) {
    const chars = my_string.split('');
    chars.reverse();
    
    const answer = chars.join('');
    return answer;
}