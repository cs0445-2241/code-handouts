public class Oct28 {

    /**
     * Returns the smallest prime number greater than or equal to {@code n}.
     * Useful for resizing hash tables to prime capacities to reduce clustering. *
     *
     * @param n initial capacity (must be ≥ 2)
     * @return next prime ≥ n
     */
    public static int nextPrimeCapacity(int n) {
        if (n <= 2)
            return 2;
        if (n % 2 == 0)
            n++;
        for (int i = n;; i += 2) {
            if (isPrime(i))
                return i;
        }
    }

    /**
     * Helper: checks if a number is prime by trial division up to SQRT(n).
     */
    private static boolean isPrime(int x) {
        if (x <= 2)
            return (x == 2);
        for (int i = 2; i * i < x; i++) {
            if (x % i == 0)
                return false;
        }
        return true;
    }

    /**
     * Inserts or replaces (key, value) in a linear-probing hash table with
     * tombstones
     * and dynamic resizing based on a load factor threshold.
     *
     * <p>
     * If (size / capacity) ≥ loadFactor, the table doubles in size and rehashes
     * all OCCUPIED entries (tombstones are skipped).
     * </p>
     *
     * @param <K>        key type (non-null)
     * @param <V>        value type
     * @param keys       key array
     * @param values     value array
     * @param states     byte array of states (0=EMPTY,1=OCCUPIED,2=TOMBSTONE)
     * @param size       number of OCCUPIED entries currently stored
     * @param key        key to insert or replace (non-null)
     * @param value      value to associate with the key
     * @param loadFactor maximum allowed occupancy ratio before resizing (e.g.,
     *                   0.75)
     * @return Object[]{K[] newKeys, V[] newValues, byte[] newStates, Integer
     *         newSize, V oldValueOrNull}
     * @throws IllegalArgumentException on null/mismatched arrays or null key
     */

    public static <K, V> Object[] putLinearProbe(
            K[] keys, V[] values, byte[] states, int size,
            K key, V value, double loadFactor) {
        if (keys == null || values == null || states == null)
            throw new IllegalArgumentException("null array(s)");
        if (keys.length != values.length || keys.length != states.length)
            throw new IllegalArgumentException("mismatching array sizes");
        if (key == null)
            throw new IllegalArgumentException("key is null");
        if (size < 0 || size > keys.length)
            throw new IllegalArgumentException("invalid size");
        if (loadFactor <= 0 || loadFactor >= 1.0)
            throw new IllegalArgumentException("invalid load factor");

        int n = keys.length;

        if ((n == 0) || (size / n >= loadFactor)) {
            int newCap = nextPrimeCapacity(2 * n);
            @SuppressWarnings("unchecked")
            K[] newK = (K[]) new Object[newCap];
            @SuppressWarnings("unchecked")
            V[] newV = (V[]) new Object[newCap];
            byte[] newS = new byte[newCap];

            for (int i = 0; i < n; i++) {
                if (states[i] == 1) {
                    int idx = (keys[i].hashCode() & 0x7fffffff) % newCap;
                    for (int probe = 0; probe < newCap; probe++, idx = (idx + 1) % newCap) {
                        if (newS[idx] == 0) {
                            newK[idx] = keys[i];
                            newV[idx] = values[i];
                            newS[idx] = 1;
                            break;
                        }
                    }
                }
            }
            keys = newK;
            values = newV;
            states = newS;
        }

        int idx = (key.hashCode() & 0x7fffffff) % n;
        int firstTombstone = -1;
        for (int i = 0; i < n; i++, idx = (idx + 1) % n) {
            if (states[idx] == 1 && key.equals(keys[idx])) {
                V oldValue = values[idx];
                values[idx] = value;
                return new Object[] { keys, values, states, size, oldValue };
            }
            if (states[idx] == 2) {
                if (firstTombstone == -1)
                    firstTombstone = idx;
            } else {
                if (firstTombstone >= 0)
                    idx = firstTombstone;
                keys[idx] = key;
                values[idx] = value;
                states[idx] = 1;
                size++;
                return new Object[] { keys, values, states, size, null };
            }
        }
        return null;
    }

    /**
     * Deletes a key (if present) in a linear-probing table by marking its slot as
     * TOMBSTONE.
     *
     * @param <K>    key type
     * @param <V>    value type
     * @param keys   key array
     * @param values value array
     * @param states state array (0/1/2)
     * @param size   current number of OCCUPIED entries
     * @param key    key to remove (non-null)
     * @return Object[]{ K[] keys, V[] values, byte[] states, Integer newSize, V
     *         removedValueOrNull, Integer removedIndexOrMinus1 }
     * @throws IllegalArgumentException on null/mismatched arrays or null key
     */
    public static <K, V> Object[] deleteLinearProbe(K[] keys, V[] values, byte[] states, int size, K key) {
        if (keys == null || values == null || states == null)
            throw new IllegalArgumentException("null array(s)");
        if (keys.length != values.length || keys.length != states.length)
            throw new IllegalArgumentException("mismatching array sizes");
        if (key == null)
            throw new IllegalArgumentException("key is null");
        if (size < 0 || size > keys.length)
            throw new IllegalArgumentException("invalid size");

        int idx = (key.hashCode() & 0x7fffffff) % keys.length;
        V oldValue = null;
        for (int i = 0; i < keys.length; i++, idx = (idx + 1) % keys.length) {
            if (states[idx] == 1 && key.equals(keys[idx])) {
                states[idx] = 2;
                size--;
                oldValue = values[idx];
                values[idx] = null;
                break;
            } else if (states[idx] == 0) {
                idx = -1;
                break;
            }
        }
        return new Object[] { keys, values, states, size, oldValue, idx };
    }

}
