class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> queue =
            new PriorityQueue<>(Collections.reverseOrder());

        for(int stone : stones) {
            queue.offer(stone);
        }

        while(queue.size() > 1) {

            int var1 = queue.poll();
            int var2 = queue.poll();

            if(var1 != var2) {
                queue.offer(var1 - var2);
            }
        }

        return queue.isEmpty() ? 0 : queue.poll();
    }
}