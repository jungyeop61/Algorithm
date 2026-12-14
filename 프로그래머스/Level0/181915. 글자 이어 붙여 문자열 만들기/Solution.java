class Solution {
    public String solution(String my_string, int[] index_list) {
        //내가 푼 답
        String answer = "";

        for (int i = 0; i < index_list.length; i++) {
            int num = index_list[i];
           String s = my_string.substring(num,num+1);
           answer += s;
        }
        return answer;
        
        // 좋은 답안
//        StringBuilder answer = new StringBuilder(index_list.length);
//        for (int index: index_list){
//            answer.append(my_string.charAt(index));
//        }
//        return answer.toString();
    }
}