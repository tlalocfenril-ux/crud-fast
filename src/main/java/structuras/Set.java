package structuras;

import org.springframework.data.web.HateoasPageableHandlerMethodArgumentResolver;

import java.util.HashSet;

public class Set {

    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        var numbers = new HashSet<Integer>();
//  tamaño



        //Añadimos elementos
         names.add("Alvaro");
         names.add("Oscar");
         names.add("Pedro");
         names.add("Juaquin@lsasj.com");
        System.out.println(names.size());



        System.out.println(names);
    //eliminar elementos
        names.remove("Pedro");
        System.out.println(names.size());
    }
}
