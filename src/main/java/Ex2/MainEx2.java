package Ex2;

import Files.ArrayStack;
import Files.Stack;
import Files.StackUtility;

public class MainEx2 {
    public static void main(String[] args) {
        Stack<Integer> S = new ArrayStack<>();
        for (int i = 1; i <= 5; i++) S.push(i);

        Stack<Integer> T = new ArrayStack<>();
        StackUtility.transfer(S, T);

        System.out.println("Is S stack empty? " + S.isEmpty());
        System.out.print("Output of T stack: ");
        while (!T.isEmpty()) System.out.print(T.pop() + " ");
        System.out.println();
    }
}
