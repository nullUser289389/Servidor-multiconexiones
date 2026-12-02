import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    void main() {

        try(
                Socket socketServidor = new Socket("localhost", 5000);
                BufferedReader lector = new BufferedReader(new InputStreamReader(socketServidor.getInputStream()));
                PrintWriter escritor = new PrintWriter(socketServidor.getOutputStream(), true);
                Scanner teclado = new Scanner(System.in)
        ){

            while(true){
                System.out.print("[+]Introduce tu mensaje : ");
                String mensaje = teclado.nextLine();
                escritor.println(mensaje);
                System.out.println(lector.readLine());

                if(mensaje.equalsIgnoreCase("salir")){
                    break;
                }
            }

        }catch (IOException ioException) {
            System.out.println(ioException.getMessage());
        }
    }
}