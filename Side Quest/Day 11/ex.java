import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ex {
    public static void main(String[] args) throws FileNotFoundException, IOException{
        try(BufferedReader read=new BufferedReader(new FileReader("accounts.txt"))){
            String k=read.readLine();
            while(k!=null){
                String[] st=k.split(",");
                System.out.println("Account Holder:"+st[0]+"|"+Integer.parseInt(st[1]));
                k=read.readLine();
            }
        }
    }
}
