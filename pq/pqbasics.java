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

        
    }
}
