import java.io.*;

public class j07001 {
    public static void main(String[] args) throws IOException, FileNotFoundException {
        ObjectInputStream os = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA.in")));
        readObject() os = ArrayList<String> list;
        for(String x : list) System.out.printf("%s", x);
    }
}
