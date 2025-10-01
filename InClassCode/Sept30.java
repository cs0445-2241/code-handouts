import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public final class Sept30 {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<10; i++){
            list.add(i);
        }
        System.out.println("Before: " + list);
        removeEvens(list);
        System.out.println("After: " + list);
    }

    /**
     * Deletes a given node from a doubly linked list in O(1) time.
     * Updates head or tail if the removed node was at either end.
     *
     * @param <T>  element type
     * @param head current head of the list (may be null)
     * @param tail current tail of the list (may be null)
     * @param x    the node to delete (must not be null)
     * @return an array of two nodes: [newHead, newTail]
     *
     * @throws IllegalArgumentException if {@code x} is null
     */
    public static <T> Node<T>[] deleteNode(Node<T> head, Node<T> tail, Node<T> x) {
        if(x == null){
            throw new IllegalArgumentException("x cannot be null");
        }
        if(head == null && tail == null)
            throw new IllegalStateException("x doesn't belong to the list");

        if(x.prev == null)
            if(x != head) throw new IllegalStateException("x doesn't belong to the list");
        if(x.next == null)
            if(x != tail) throw new IllegalStateException("x doesn't belong to the list");
        
        Node<T> nodeAfter = x.next;
        Node<T> nodeBefore = x.prev;
        
        if(nodeBefore != null)
            nodeBefore.next = nodeAfter;
        else
            head = nodeAfter;

        if(nodeAfter != null)
            nodeAfter.prev = nodeBefore;
        else
            tail = nodeBefore;

        x.prev = x.next = null;

        @SuppressWarnings("unchecked")
        Node<T>[] result = (Node<T>[]) new Node[]{head, tail};
        return result;
    }

    /** Doubly-linked node. */
    public static class Node<T> {
        T data;
        Node<T> prev, next;

        public Node(T data) {
            this.data = data;
        }
    }

    /**
     * Removes all even integers from an ArrayList using its iterator.
     *
     * @param list the ArrayList to filter (must not be null)
     */
    public static void removeEvens(ArrayList<Integer> list) {
        if(list == null){
            throw new IllegalArgumentException("list cannot be null");
        }
        Iterator<Integer> iter = list.iterator();
        while(iter.hasNext()){
            Integer nextInt = iter.next();
            if(nextInt % 2 == 0){
                iter.remove();
                //list.remove(nextInt); <=== This will cause concurrent modification exception the next time next() is called   

            }
        }
        
    }

}