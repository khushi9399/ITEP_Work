import java.io.*;

class Test{
    public static void main(String args[]){
        File f= new File("java");
        try{
        if(f.exists()){
            System.out.println(f.isFile());
            System.out.println(f.getName());
            System.out.println(f.getAbsolutePath());
        } else {
            System.out.println("File not exist.");
            f.createNewFile();

        }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}