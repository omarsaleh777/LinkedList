import java.util.LinkedList;
public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> List1 = new LinkedList<>();
        List1.add(20);
        List1.add(40);
        List1.add(60);
        List1.add(80);
        List1.add(100);
        System.out.println("List1 elements: "+List1);
        List1.addLast(120);
        List1.add(0,0);
        System.out.println("List1 elements: "+List1);
        System.out.println("is element (0) is in the List?: "+List1.contains(0));
        List1.remove(4);
        List1.set(1,10);
        System.out.println("List1 size: "+List1.size());
        System.out.println("the elements of List1:");
        for (Integer i : List1) {
            System.out.println(i);
        }
    }
}