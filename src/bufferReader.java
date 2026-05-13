// IN CASE SCANNER CLASS LOAD HI NHI HO RAHI
import java.io.*;
public class bufferReader{
    public static void main(String[] args) {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

        try{
            int a = Integer.parseInt(br.readLine());
            double b = Double.parseDouble(br.readLine());
            byte c= Byte.parseByte(br.readLine());
            boolean d= Boolean.parseBoolean(br.readLine());
            String name = br.readLine();
            System.out.println(a);
            System.out.println(b);
            System.out.println(c);
            System.out.println(d);
            System.out.println(name);

        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
