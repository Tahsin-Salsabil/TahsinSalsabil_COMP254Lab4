package Files;

public final class StackUtility {
    private StackUtility() {}
    public static <E> void transfer(Stack<E> S, Stack<E> T) {
        while (!S.isEmpty()) T.push(S.pop());
    }
}
