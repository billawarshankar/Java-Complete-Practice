import java.util.ArrayList;

import java.util.Collections;

public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        //ArrayList<String> list2 = new ArrayList<String>();
        //  ArrayList<Boolean> list3 = new ArrayList<Boolean>();
        //ADD element operation
        list.stream().toArray();
        list.add(2);
        list.add(5);
        list.add(3);
        System.out.println(list);
        //get
        int element = list.get(2); //in this get we can access the element in the list
        System.out.println(element);
        //if we want add element in between the list
        list.add(1, 3);
        System.out.println(list);
        //set ie used to change the index value mean it having already now we are changing the index
        list.set(0, 8);
        System.out.println(list);
        //delete element
        list.remove(3);
        System.out.println(list);
        //we want arraylist size
        int size = list.size();
        System.out.println(size);
        //loops
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));

            //sort
            Collections.sort(list);
            System.out.println(list);
        }

    }

}
