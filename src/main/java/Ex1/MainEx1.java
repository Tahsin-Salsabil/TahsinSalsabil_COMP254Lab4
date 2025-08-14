package Ex1;

import Files.Position;
import Files.PositionalList;
import Files.LinkedPositionalList;

public class MainEx1 {
    public static void main(String[] args) {
        PositionalList<Integer> list = new LinkedPositionalList<>();
        Position<Integer> p0 = list.addLast(5);
        Position<Integer> p1 = list.addLast(10);
        Position<Integer> p2 = list.addLast(15);

        System.out.println("indexOf(p0) = " + list.indexOf(p0));
        System.out.println("indexOf(p1) = " + list.indexOf(p1));
        System.out.println("indexOf(p2) = " + list.indexOf(p2));

        PositionalList<Integer> other = new LinkedPositionalList<>();
        Position<Integer> q = other.addLast(999);
        try {
            System.out.println(list.indexOf(q));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid position not accepted");
        }
    }
}
