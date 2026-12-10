//WRITE TEXT TO A FILE AND READ IT BACK.

import java.io.*;

public class Exercise10 {
    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("myfile.txt");
            fw.write("Hello Java!");
            fw.close();

            FileReader fr = new FileReader("myfile.txt");

            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
            fr.close();
        } catch (IOException e) {
            System.out.println("File error!");
        }
    }
}
