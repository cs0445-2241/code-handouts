import java.util.Arrays;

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
        
        if((tail + 2)%a.length == head){
            @SuppressWarnings("unchecked")
            T[] newArray = (T[])new Object[2*a.length];
            int i, j;
            for(i=head, j=0; i!=tail; i=(i+1)%a.length,j++){
                newArray[j] = a[i];
            }
            newArray[j++] = a[i];
            a = newArray;
            head = 0;
            tail = j;
        }
        a[(tail+1)%a.length] = x;
        tail = (tail + 1) % a.length;  
        
        
        return new Object[] { a, head, tail };
    }










    /**
     * Puts (or replaces) an entry in a "dictionary" implemented via parallel
     * arrays.
     * Uses linear search over {@code keys[0..size-1]} with
     * {@link Object#equals(Object)}.
     * If the key is present, its value is replaced; otherwise the key/value is
     * appended.
     *
     * <p>
     * <b>State format:</b> (keys, values, size) where {@code size} is the logical
     * count
     * (0..keys.length). This method returns {@code Object[]{K[] newKeys, V[]
     * newValues, Integer newSize, V oldValue}}.
     * </p>
     *
     * <p>
     * <b>Amortized behavior:</b> append is O(1) amortized with geometric resizing;
     * lookup/replace is O(n).
     * </p>
     *
     * @param <K>    key type
     * @param <V>    value type
     * @param keys   backing array of keys (length == values.length)
     * @param values backing array of values (parallel to keys)
     * @param size   logical number of stored pairs (0 ≤ size ≤ keys.length)
     * @param key    key to insert or replace (must not be null)
     * @param value  value to associate with the key (may be null)
     * @return Object[]{K[] newKeys, V[] newValues, Integer newSize, V
     *         oldValueOrNull}
     * @throws IllegalArgumentException if {@code keys} or {@code values} is null,
     *                                  lengths differ, or {@code size} is invalid
     * @throws NullPointerException     if {@code key} is null
     */
    public static <K, V> Object[] putParallelDict(K[] keys, V[] values, int size, K key, V value) {
        if(key == null) throw 
            new NullPointerException("Key to add cannot be null");
        if((size < 0) || (size > keys.length) || 
            (keys.length != values.length))
            throw new IllegalArgumentException("Problem with sizes");
        
        for(int i=0; i<size; i++){
            if(key.equals(keys[i])){
                V oldValue = values[i];
                values[i] = value;
                return new Object[]{keys, values, size, oldValue};
            }
        }

        if(size == keys.length){
            keys = Arrays.copyOf(keys, 2*keys.length);
            values = Arrays.copyOf(values, 2*values.length);
        }
        
        keys[size] = key;
        values[size] = value;
        size++;        
        return new Object[] { keys, values, size, null };
    }

}
