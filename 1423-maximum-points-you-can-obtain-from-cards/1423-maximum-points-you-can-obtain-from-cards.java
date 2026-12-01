class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int size = cardPoints.length;
        int windowSize = size-k;
        int Msum = 0;
        for (int points : cardPoints){
            Msum += points ;
        }
        if(windowSize <= 0) return Msum;
        int sum =0;
        int minsum =0;
        for(int j = 0; j < windowSize; j++){
            sum += cardPoints[j];
        }
        minsum = sum;
        for(int j = windowSize; j < size; j++){
            sum += cardPoints[j];
            sum -= cardPoints[j-windowSize];
            minsum = Math.min(sum, minsum);
        }
        return (Msum - minsum); 
    }
}