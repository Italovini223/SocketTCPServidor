package multithread;

import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Cris
 */
public class ServidorConversa extends Thread {

    private Socket socket;
    private DataInputStream entrada;
    private DataOutputStream saida;

    public ServidorConversa(Socket socket) throws IOException {
        this.socket = socket;
        entrada = new DataInputStream(this.socket.getInputStream());
        saida = new DataOutputStream(this.socket.getOutputStream());
        //leitura
        new Thread() {
            @Override
            public void run() {
                while (true) {
                    try {
                        String mensagem = entrada.readUTF();
                        System.out.print("Cliente: " + mensagem);
                    } catch (IOException e) {
                        System.out.println("Erro ao receber mensagem: " + e.getMessage());
                    }
                }
            }
        }.start();
    }

    @Override
    public void run() {
        Scanner leitor = new Scanner(System.in);
        //escrita
        while (true) {
            try{
                System.out.print("Servidor: ");
                String mensagem = leitor.nextLine();
                saida.writeUTF(mensagem);
            }catch(IOException e){
                System.out.println("Erro ao enviar mensagem: "+ e.getMessage());
            }
        }
    }

}
