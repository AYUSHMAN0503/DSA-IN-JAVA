//https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/

public class obtainPtsFromCards {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;

        // take k cards all from left first
        int leftSum = 0;
        for (int i = 0; i < k; i++) {
            leftSum += cardPoints[i];
        }
        int maxPoints = leftSum;
        //now add one card from right one by one
        // remove one from left as you add right
        int rightSum =0;
        for(int i =0; i<k; i++){
            rightSum+= cardPoints[n-1-i];
            leftSum-=cardPoints[k-1-i];
            // take i+1 cards
            maxPoints = Math.max(maxPoints, leftSum+rightSum);
        }
        return maxPoints;
    }
    public static void main(String[] args) {
        obtainPtsFromCards s = new obtainPtsFromCards();
        int[] cardPoints = {1,2,3,4,5,6,1};
        int k = 3;
        System.out.println(s.maxScore(cardPoints, k)); // expected 12
    }
}
