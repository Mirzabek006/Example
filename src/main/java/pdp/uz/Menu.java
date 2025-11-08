package pdp.uz;

import service.GroupService;
import service.StudentService;

import java.io.IOException;
import java.net.URISyntaxException;

import static AppUtills.AppUtills.scannerInt;

public class Menu {
    public static void run() throws URISyntaxException, IOException, InterruptedException {
       w: while(true){
           System.out.println("""
                   1.GruopService
                   2.StudentService
                   3.Exit
                   
                   """);
           switch (scannerInt.nextInt()){
               case 1->{
                 GroupService.run();
               }
               case 2->{
                   StudentService.run();
               }
               case 3->{
                   System.out.println("--------");
               break w;
               }
               default ->  System.out.println("Invalid Input");
           }
        }
    }
}
