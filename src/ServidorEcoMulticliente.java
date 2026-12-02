import java.io.*;
import java.net.*;

public class ServidorEcoMulticliente {
    void main() throws IOException {

        try(ServerSocket servidor = new ServerSocket(5000)){
            System.out.println("[+]Servidor inicializado...");
            System.out.println();

            int contador = 0;

            while(true){
                Socket cliente = servidor.accept();
                System.out.println();
                contador++;
                Thread hiloConexion = new Thread(()->{
                    System.out.println("[+]Nuevo cliente conectado..." + Thread.currentThread().getName());
                    atender(cliente);
                }, "Cliente-" + contador);
                hiloConexion.start();
            }
        }
    }

    private static void atender(Socket cliente){

        try(BufferedReader lector = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
            PrintWriter escritor = new PrintWriter(cliente.getOutputStream())){

            String mensaje;
            while( (mensaje = lector.readLine()) != null ){

                if(mensaje.equalsIgnoreCase("salir")){
                    escritor.println("[ServidorEco] Hasta luego!");
                    break;
                }

                System.out.println("["+Thread.currentThread().getName()+"] : " + mensaje);
                escritor.println("[ServidorEco] " + mensaje);
            }
            System.out.println("["+Thread.currentThread().getName()+"] Se ha desconectado");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}