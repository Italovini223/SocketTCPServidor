package multicast;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.net.Socket;
/**
 *
 * @author Cris
 */
public class Servidor {
    static ArrayList<Socket> clientes = new ArrayList<>();
    public static void main(String[] args) {
        //SERVERSOCKET
        try{
            ServerSocket server = new ServerSocket(1500);
            System.out.println("Servidor Iniciado!");
  
            while(true){
                //ACEPT 
                Socket socket = server.accept();
                System.out.println("Cliente conectado: "+ socket.getInetAddress().getHostAddress());
                //SOCKET
                clientes.add(socket);
                //RECEIVE
                new Thread(){
                
                    @Override
                    public void run(){
                        try{
                        DataInputStream entrada = new DataInputStream(socket.getInputStream());
                        while(true){
                            String mensagem = entrada.readUTF();
                            System.out.println(mensagem);
                            //SEND - LISTA
                            dispararMensagem(mensagem);
                        }
                        }catch(IOException e){
                            System.out.println("Erro ao receber/enviar mensagem! "+ e.getMessage());
                        }
                    }
                }.start();

            }
        }catch(IOException e){
            System.out.println("Erro ao conectar o servidor! "+ e.getMessage());
        }
    }
    private static void dispararMensagem(String mensagem)throws IOException{
        for(Socket socket: clientes){
            
            DataOutputStream saida = new DataOutputStream(socket.getOutputStream());
            saida.writeUTF(mensagem);
        }
    }
}
