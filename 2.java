import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(5000);
            System.out.println("Waiting for client...");

            Socket s = ss.accept();

            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            File f = new File(in.readLine());

            if (f.exists() && f.isFile()) {
                out.println("FILE_FOUND");

                BufferedReader fr = new BufferedReader(new FileReader(f));
                String line;

                while ((line = fr.readLine()) != null)
                    out.println(line);

                out.println("END_OF_FILE");
                fr.close();
            } else {
                out.println("FILE_NOT_FOUND");
            }

            s.close();
            ss.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
import java.io.*;
import java.net.*;
import java.util.*;

public class FileClient {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 5000);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter file name: ");
            out.println(sc.nextLine());

            String msg = in.readLine();

            if (msg.equals("FILE_FOUND")) {
                System.out.println("File contents:");

                String line;
                while ((line = in.readLine()) != null &&
                       !line.equals("END_OF_FILE"))
                    System.out.println(line);
            } else {
                System.out.println("File not found.");
            }

            s.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

