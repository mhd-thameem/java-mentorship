import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
public class FileHandling {
    public static void main(String[] args) throws IOException{
        try(FileWriter writer=new FileWriter("accounts.txt")){
        writer.write("Azeem,30000");
        writer.write(System.lineSeparator());
        writer.write("Kareem,15000");
        writer.write(System.lineSeparator());
        writer.write("Rahim,8000");
        writer.write(System.lineSeparator());
        }
        try(BufferedReader read=new BufferedReader(new FileReader("accounts.txt"))){
        String s=read.readLine();
        while(s!=null){
            System.out.println(s);
            s=read.readLine();
        }
        }
    }
}
