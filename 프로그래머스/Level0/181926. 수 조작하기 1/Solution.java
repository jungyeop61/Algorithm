class Solution {
    public int solution(int n, String control) {
        int answer = n;

        for (int i = 0; i < control.length(); i++) {
           char str =  control.charAt(i);

           if(str == 'w'){
            answer += 1;
           }else if (str == 's'){
               answer -= 1;
           }else if(str == 'd'){
               answer += 10;
           }else if (str == 'a'){
               answer -= 10;
           }
        }
        return answer;
    }
}