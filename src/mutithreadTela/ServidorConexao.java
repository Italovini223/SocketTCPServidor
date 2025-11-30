package mutithreadTela;
import multithread.*;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
/**
 *
 * @author Cris
 */
public class ServidorConexao {
    public static void main(String[] args) {
        try{
            ServerSocket server = new ServerSocket(1500);
            System.out.println("Servidor iniciado!");
            while(true){
                Socket socket = server.accept();
                System.out.println("Cliente conectado!");
                ServidorConversa conversa = new ServidorConversa(socket);
                conversa.setVisible(true);
            }
        }catch(IOException e ){
            System.out.println("Erro na conexao: "+ e.getMessage());
        }
    }
}
