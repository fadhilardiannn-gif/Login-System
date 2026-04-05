import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class LoginSystem {
    static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) throws IOException {
        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login"); 
            System.out.println("3. Keluar"); 
            System.out.print("Pilih: "); 

            int pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                register();
            } else if (pilih == 2) {
                login();
            } else {
                break;
            }    
        }
    }

    static void register() throws IOException {
        System.out.print("Username: ");
        String user = input.nextLine();

        System.out.print("Password: ");
        String pass = input.nextLine();

        FileWriter fw = new FileWriter("user.txt",true);
        fw.write(user + ":" + pass + "\n");
        fw.close();

        System.out.println("Registrasi berhasil!");
    }

    static void login() throws IOException {
        System.out.print("Username: ");
        String user = input.nextLine();

        System.out.print("Password: ");
        String pass = input.nextLine();

        File file = new File("user.txt");
        Scanner reader = new Scanner(file);

        boolean berhasil = false;

        while (reader.hasNextLine()) {
            String data = reader.nextLine();
            String[] parts = data.split(":");

            if (parts[0].equals(user) && parts[1].equals(pass)) {
                berhasil = true;
                break;
            }
        }

        reader.close();

        if(berhasil) {
            System.out.println("Login berhasil!");
        } else {
            System.out.println("Login gagal!");
        }

    }
}