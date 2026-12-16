package pq;

import java.util.Collections;
import java.util.PriorityQueue;

public class pqbasics {
    public static void main(String[] args) {
        // min heap declaration
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.offer(1);

        // max heap declaration
        PriorityQueue<Integer> pq2=new PriorityQueue<>(Collections.reverseOrder());
        pq2.offer(2);
        pq.poll();

        // sort based on first element (ascending)
        PriorityQueue<int[]> pq3=new PriorityQueue<>((a,b)->a[0]-b[0]);
        pq3.offer(new int[]{1,2});

        // sort based on second element (descending)
        PriorityQueue<int[]> pq4=new PriorityQueue<>((a,b)->Integer.compare(b[1],a[1]));
        pq4.offer(new int[]{1,2});
    }
}
