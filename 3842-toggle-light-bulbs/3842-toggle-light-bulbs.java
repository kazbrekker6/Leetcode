class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[102];

        for(int bulb : bulbs){
            arr[bulb] = !arr[bulb];
        }

        List<Integer> result = new ArrayList<>();
        for(int i = 1; i <= 101; i++){
            if(arr[i]) result.add(i);
        }
        return result;
    }
}