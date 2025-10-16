import java.util.*;

import org.w3c.dom.Node;

public final class Oct2 {
    /**
     * Simple state object to simulate an array-based iterator.
     */
    public static class ArrayIterState<T> {
        T[] data; // backing array
        int size; // logical size
        int cursor; // index of next element to return
        boolean canRemove; // true if next() was just called

        public ArrayIterState(T[] data, int size) {
            this.data = data;
            this.size = size;
            this.cursor = 0;
            this.canRemove = false;
        }
    }

    /**
     * Returns the next element and updates state.
     */
    public static <T> T arrayNext(ArrayIterState<T> st) {
        return null;
    }

    /**
     * Removes the last returned element and shifts left.
     */
    public static <T> void arrayRemove(ArrayIterState<T> st) {

    }

    /**
     * Node for singly linked list.
     */
    public static class Node<T> {
        T data;
        Node<T> next;

        Node(T d) {
            data = d;
        }
    }

    /**
     * Iterator state for singly linked list using only head and nextNode.
     */
    public static class LinkedIterState<T> {
        Node<T> head; // start of list (may change if head is removed)
        Node<T> nextNode; // next node to return
        Node<T> lastReturned; // node returned by last call to next()
        boolean canRemove; // true if next() was just called

        public LinkedIterState(Node<T> head) {
            this.head = head;
            this.nextNode = head;
            this.lastReturned = null;
            this.canRemove = false;
        }
    }

    /**
     * Returns the next element and advances nextNode.
     */
    public static <T> T linkedNext(LinkedIterState<T> st) {
        if(st.nextNode == null)//cursor at the end
            throw new NoSuchElementException("no next item");
        T result = st.nextNode.data;
        st.lastReturned = st.nextNode;
        st.nextNode = st.nextNode.next;
        st.canRemove = true;
        return result;
    }

    /**
     * Removes the element returned by the most recent {@link #linkedNext}
     *
     * @param st iterator state
     * @throws IllegalStateException if next() was not called
     */
    public static <T> void linkedRemove(LinkedIterState<T> st) {
        if(!st.canRemove)
            throw new IllegalStateException("cannot call remove");

        Node<T> toRemove = st.lastReturned;
        if(toRemove == st.head){
            st.head = st.head.next;
        }  else if(toRemove.next != null){
            Node<T> nodeAfter = toRemove.next;
            toRemove.data = nodeAfter.data;
            toRemove.next = nodeAfter.next;
        } else { //the last node
            Node<T> nodeBefore = st.head;
            while(nodeBefore.next != toRemove){
                nodeBefore = nodeBefore.next;
            }
            nodeBefore.next = null;
        } 
        st.canRemove = false;
    }

}