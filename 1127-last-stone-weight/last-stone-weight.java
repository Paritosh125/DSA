class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int i = 0 ; i < stones.length ; i++)
        {
            pq.add(stones[i]);
        }

        while(pq.size() >= 2)
        {
            int y = pq.poll();
            int x = pq.poll(); 

            if(x!= y)
            {
                y = y-x ; 
                pq.add(y);
            }
        }
        if(!pq.isEmpty())
        return pq.peek();
        else
        return 0;
    }
}