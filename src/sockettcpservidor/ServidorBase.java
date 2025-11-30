package sockettcpservidor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


/**
 *
 * @author Cris
 */
public class ServidorBase {

    public static void main(String[] args) {
        
        try {
            ServerSocket conexao = new ServerSocket(1500);
            System.out.println("Servidor iniciado!");
            //OPERAÇÃO BLOQUEANTE
            Socket socket = conexao.accept();
            System.out.println("Cliente aceito!");
            DataInputStream entrada = new DataInputStream(socket.getInputStream());
            DataOutputStream saida = new DataOutputStream(socket.getOutputStream());
            //OPERAÇÃO BLOQUEANTE
            String mensagem = entrada.readUTF();
            System.out.println("Mensagem recebida: " + mensagem);
            mensagem = "Olá, mundo do servidor!";
            saida.writeUTF(mensagem);
            System.out.println("Mensagem enviada: " + mensagem);
        } catch (IOException e) {
            System.out.println("Erro ao conectar/enviar mensagem: " + e.getMessage());
        }
    }

}
