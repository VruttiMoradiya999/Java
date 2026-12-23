package ArrayList;

import java.util.*;

public class basicArrayList {
    public static void main(String args[]) {

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<Boolean> list3 = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        System.out.println(list);

        int element = list.get(2);
        System.out.println(element);
        list.remove(2);
    }
}