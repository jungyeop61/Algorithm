class Solution {
    public int solution(int[] num_list) {
        int multiply = 1;
        int sum = 0;
        for (int i = 0; i < num_list.length; i++) {
            multiply = num_list[i] * multiply;
            sum += num_list[i];
        }
        if(multiply > sum * sum){
            return 0;
        }else if (multiply < sum * sum){
            return 1;
        }
        return 0;
    }
}