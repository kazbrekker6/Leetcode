class Solution {
    public int minimumBuckets(String hamsters) {
        int countFood = 0;
        int i = 0;

        while(i < hamsters.length()){
            if(hamsters.charAt(i) == 'H'){
                if(i+1 < hamsters.length() && hamsters.charAt(i+1) == '.'){
                    countFood++;
                    i+=3;
                }
                else if(i-1 >= 0 && hamsters.charAt(i-1) == '.'){
                    countFood++;
                    i+=1;
                }
                else{
                    return -1;
                }
            }
            else{
                i++;
            }
        }
        return countFood;
    }
}