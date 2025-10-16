public class Oct16 {
    /**
     * Enqueues a new element into a circular array queue
     * where {@code tail + 1} (mod capacity) is the next insertion point.
     *
     * <p>
     * If the queue is full, the array is resized (doubled)
     * and elements are realigned starting at index 0.
     * </p>
     *
     * @param <T>  element type
     * @param a    backing array
     * @param head index of the front element
     * @param tail index of the last element (a.length–1 if initially empty)
     * @param x    value to enqueue
     * @return Object[] → {T[] newArray, Integer newHead, Integer newTail}
     */

    public static <T> Object[] enqueueCircularQueue(T[] a, int head, int tail, T x) {
        return new Object[] { a, head, tail };
    }

}
