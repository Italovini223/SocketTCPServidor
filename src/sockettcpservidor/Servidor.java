package sockettcpservidor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

/**
 *
 * @author Cris
 */
public class Servidor {
    static Socket socket;
    
    public static void conversa(Socket socket) throws IOException{
        Scanner leitor = new Scanner(System.in);
        DataInputStream entrada = new DataInputStream(socket.getInputStream());
        DataOutputStream saida = new DataOutputStream(socket.getOutputStream());
        while(true){
            //OPERAÇÃO BLOQUEANTE
            String mensagem = entrada.readUTF();
            System.out.println("Mensagem recebida: " + mensagem);
            System.out.print("Servidor: ");
            mensagem = leitor.nextLine();
            saida.writeUTF(mensagem);
            System.out.println("Mensagem enviada: " + mensagem);
        }
    }
    
    public static void main(String[] args) {
        
        try {
            ServerSocket conexao = new ServerSocket(1500);
            System.out.println("Servidor iniciado!");
            
            //PROCESSO ACEITE DE CONEXÃO!
            new Thread(){
                public void run(){
                    while(true){
                        try{
                        //OPERAÇÃO BLOQUEANTE
                            socket = conexao.accept();
                            System.out.println("Cliente aceito!");
                            conversa(socket);
                        }catch(IOException e){
                            System.out.println("Erro na conexao: "+ e.getMessage());
                        }
                    }
                }
            }.start();
            
            
        } catch (IOException e) {
            System.out.println("Erro ao conectar/enviar mensagem: " + e.getMessage());
        }
    }

}
