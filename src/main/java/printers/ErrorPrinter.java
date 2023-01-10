package printers;

import java.util.List;

public class ErrorPrinter {
    public static void print(List<String> errors){
        for(String error: errors){
            System.out.println(error);
        }
    }
}
