public class Oct23 {
    /**
     * Looks up a key in a linear-probing hash table with tombstones.
     *
     * <p>
     * States: 0=EMPTY, 1=OCCUPIED, 2=TOMBSTONE. Search stops on the first EMPTY
     * slot or after probing all slots. Tombstones do NOT stop search.
     * </p>
     *
     * @param <K>    key type (must not be null)
     * @param keys   key array
     * @param values value array (parallel to keys)
     * @param states state array (0=EMPTY,1=OCCUPIED,2=TOMBSTONE)
     * @param key    key to find (non-null)
     * @return Object[]{ Integer indexOrMinus1, V valueOrNull }
     * @throws IllegalArgumentException if arrays have mismatched lengths or key is
     *                                  null
     */
    public static <K, V> Object[] getLinearProbe(K[] keys, V[] values, 
                                                 byte[] states, K key) {
    
        if((key == null) || (keys.length != values.length) ||
            (keys.length != states.length)){
                throw new IllegalArgumentException();
        }
        int n = keys.length;
        int hashIndex = (key.hashCode()) % n;
        if(hashIndex < 0) hashIndex += n;

        for(int i=hashIndex; states[i] != 0; i=(i+1)%n){
            if((states[i] == 1) && (key.equals(keys[i]))){
                return new Object[]{i, values[i]};
            }
        }
        return new Object[]{-1, null};
    }
}
