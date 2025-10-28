package FileHandling;
import java.io.*;


public class Filehandling {
    public static void main(String args[]) throws Exception{
        File  fl = new File("Keshu");
        fl.createNewFile();
        System.out.println(fl.exists());



        FileReader fr = new FileReader(fl);
        char[] chr = new char[(int) fl.length()];
        fr.read(chr);
        for(char ch : chr){
            System.out.println(ch);
        }

    }
}
