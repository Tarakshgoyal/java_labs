package createfile;
import java.io.*;
public class file {
    public static void main(String[] args) {
        try {
            File file = new File("taraksh.txt");

            if (file.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }
            FileWriter fw = new FileWriter(file);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("Dilwale Dulhania Le Jayenge");
            bw.newLine();
            bw.write("Kuch Kuch Hota Hai");
            bw.newLine();
            bw.write("Chak De India");
            bw.newLine();
            bw.write("My Name Is Khan");
            bw.newLine();
            bw.write("Pathaan");
            bw.close();
            fw.close();
            System.out.println("\nMovies written to file.\n");
            FileReader fr1 = new FileReader(file);
            BufferedReader br1 = new BufferedReader(fr1);
            System.out.println("Reading Character by Character:");
            int ch;
            while ((ch = br1.read()) != -1) {
                System.out.print((char) ch);
            }
            br1.close();
            fr1.close();
            FileReader fr2 = new FileReader(file);
            BufferedReader br2 = new BufferedReader(fr2);
            System.out.println("\n\nReading Line by Line:");
            String line;
            while ((line = br2.readLine()) != null) {
                System.out.println(line);
            }
            br2.close();
            fr2.close();
            FileReader fr3 = new FileReader(file);
            BufferedReader br3 = new BufferedReader(fr3);
            StringBuilder sb = new StringBuilder();
            String data;
            while ((data = br3.readLine()) != null) {
                sb.append(data).append("\n");
            }
            System.out.println("\nReading Whole File as String:");
            System.out.println(sb.toString());
            
            br3.close();
            fr3.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}