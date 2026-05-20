import java.io.*;
import java.util.*;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        File f = new File("java");
        try{
            if(f.exists()){
                FileInputStream fin = new FileInputStream(f);
                StringBuilder sb = new StringBuilder();

                while(true){
                    int i = fin.read();
                    if(i == -1) break;
                    sb.append((char)i);
                }

                System.out.println(sb.toString());
                System.out.println("Read successfully.");

            } else {
                System.out.println("File not exist");
            }
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}