import java.io.*;
import java.util.*;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        File f = new File("java");
        try{
            if(f.exists()){
                FileOutputStream fout = new FileOutputStream(f);
                System.out.println("Press Enter twice to end:");
                StringBuilder sb = new StringBuilder();
                while(true){
                    String line = sc.nextLine();
                    if(line.isEmpty()) break;
                    sb.append(line).append("\n");
                }
                byte data[] = sb.toString().getBytes();
                fout.write(data);
                fout.close();
                System.out.println("Write operation success");
            } else {
                System.out.println("File not exist");
            }
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}