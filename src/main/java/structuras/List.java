package structuras;

import java.util.ArrayList;

public class List {
    public static void main(String[] args){

        ArrayList<String> names = new ArrayList<>();
        var number = new ArrayList<Integer>();

        System.out.println(names.size());

        names.add("chucho");

        names.add("Raul");
        names.add("Saul");
        names.set(0,"pedrioto");
        names.remove(0);
        System.out.println(names.get(2));

    }

}
