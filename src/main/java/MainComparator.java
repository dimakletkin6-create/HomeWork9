import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainComparator {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("hello");
        list.add("I");
        list.add("performance");
        list.add("bye");

        System.out.println(list);
        list.sort(new ComparatorStringsByLengthReverse());

        System.out.println(list);


        ArrayList<String> list1 = new ArrayList<>();
        list1.add ("Banana");
        list1.add ("Pineapple");
        list1.add ("Apple");
        list1.add ("Dog");

        System.out.println(list1);
        list1.sort(new ComparatorStringByABC());
        System.out.println(list1);
    }




}

