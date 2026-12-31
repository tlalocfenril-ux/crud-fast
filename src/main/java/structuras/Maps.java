package structuras;

import java.util.HashMap;

public class Maps {
    public static void main(String[] args) {
        HashMap<String,String> names = new HashMap<>();
        var numbers = new HashMap<Integer, String>();

        names.put("Alvaro","Alvaro@hotmai.com");
        names.put("Saul", "sdf@lkjg.com");
        names.put("Pedro", "pedrasdo@lkjg.com");
        System.out.println(names.size());
        System.out.println(names);

        System.out.println(names.get("Alvaro"));
        System.out.println( names.containsValue("pedrasdo@lkg.com"));

        //eliminar elementos
        names.remove("Saul");

        System.out.println(names);
    }
}
