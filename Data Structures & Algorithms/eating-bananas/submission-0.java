class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int biggest = 0;
        for(int i = 0; i<piles.length; i++){
            if(piles[i]>= biggest){
                biggest = piles[i];
            }
        }
        int left = 1;
        int right = biggest;
        int answer = biggest;
        while(left<=right){
            int middle = (left+right)/2;
            long totalHours = 0;
            for(int j = 0; j<piles.length;j++){
                totalHours += Math.ceil((double)piles[j]/middle);
            }
            if(totalHours <= h){
                answer = middle;
                right = middle -1;
            }else{
                left = middle + 1;
            }
        }
        return answer;
        }
        
    }

