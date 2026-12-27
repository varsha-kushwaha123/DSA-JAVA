class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int adults = numAdults;
        int children = numChildren + 1;
        int time = 0;

        while (children > 0) {

            int childCandy = 8;
            int adultCandy = 4;

            // Distribute candies to adults first
            int giveAdults = Math.min(adults, adultCandy);
            adults -= giveAdults;

            // Unused adult candies go to children
            childCandy += (4 - giveAdults);

            // Distribute candies to children
            int giveChildren = Math.min(children, childCandy);
            children -= giveChildren;

            // Bob receives a candy if all children are finished
            if (children == 0) {
                return time;
            }

            // Unused children's candies go to adults
            int remaining = childCandy - giveChildren;
            adults = Math.max(0, adults - remaining);

            time += 5;
        }

        return time;
        
    }
}