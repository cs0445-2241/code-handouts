import java.util.NoSuchElementException;
import java.util.Stack;

public class Oct14 {

    /**
     * Pops and returns the top element from one of two stacks that share a single
     * array.
     *
     * <p>
     * Stack 0 grows left-to-right from index 0; Stack 1 grows right-to-left from
     * the end. Both share the same array and cannot overlap.
     * </p>
     *
     * @param <T>   element type
     * @param a     backing array containing both stacks
     * @param top0  index of the top of the left stack (−1 if empty)
     * @param top1  index of the top of the right stack (a.length if empty)
     * @param which which stack to pop: 0 (left) or 1 (right)
     * @return a two-element Object[] → {poppedValue, newTopIndex}
     * @throws IllegalArgumentException         if which is not 0 or 1
     * @throws java.util.NoSuchElementException if the chosen stack is empty
     */
    public static <T> Object[] popTwoArrayStack(T[] a, int top0, int top1, int which) {
        if(which == 0){
            if(top0 < 0) throw new NoSuchElementException("Left stack is empty");
            T result = a[top0];
            top0--;
            return new Object[]{result, top0};
        } else if(which == 1){
            if(top1 == a.length) throw new NoSuchElementException("Right stack is empty");
            T result = a[top1];
            top1++;
            return new Object[]{result, top1};
        } else {
            throw new IllegalArgumentException("Wrong Which value");
        }
    }

    /**
     * Transfers all elements from {@code src} to {@code dest} while preserving
     * order.
     * <p>
     * Example: *
     * 
     * <pre>
     * src (top → bottom): [C, B, A]
     * dest (before): []
     * after transfer:
     * src  = []
     * dest (top → bottom): [C, B, A]
     * </pre>
     * </p>
     *
     * @param <T>  element type
     * @param src  source stack (emptied by this method)
     * @param dest destination stack (receives all elements in same order)
     */
    public static <T> void transferStack(Stack<T> src, Stack<T> dest) {
        Stack<T> temp = new Stack<>();

        while(!src.isEmpty()){
            T data = src.pop();
            temp.push(data);
        }

        while(!temp.isEmpty()){
            dest.push(temp.pop());
        }
    }

}
