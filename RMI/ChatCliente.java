
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;   
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;


public class ChatCliente extends UnicastRemoteObject implements IChatCliente {

    private String meuNome;

    protected ChatCliente(String nome) throws RemoteException {
        super();
        this.meuNome = nome;
    }

    @Override
    public void receberMensagem(String mensagem) throws RemoteException {
        // Este método é chamado remotamente pelo Servidor ou por OUTRO Cliente
        System.out.println("\n" + mensagem);
        System.out.print("Voce > ");
    }

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            
            // 1. Conectar ao Registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            IChatServidor servidor = (IChatServidor) registry.lookup("ServidorChat");

            // 2. Login
            System.out.print("Digite seu Nickname: ");
            String nome = scanner.nextLine();
            
            ChatCliente eu = new ChatCliente(nome);
            
            if (!servidor.login(nome, eu)) {
                System.out.println("Erro: Nome ja em uso.");
                System.exit(0);
            }

            System.out.println("Logado! Comandos: '/lista' ou '/p @nome msg' ou digite normal para broadcast.");
            System.out.print("Voce > ");

            // 3. Loop de Chat
            while (true) {
                String input = scanner.nextLine();

                if (input.startsWith("/lista")) {
                    System.out.println("Online: " + servidor.listarUsuarios());
                
                } else if (input.startsWith("/p ")) {
                    // Lógica P2P: /p @joao oi
                    String[] partes = input.split(" ", 3);
                    if (partes.length < 3) continue;
                    
                    String alvo = partes[1].replace("@", ""); 
                    String msg = partes[2];

                    // Busca o objeto remoto do colega
                    IChatCliente colega = servidor.buscarCliente(alvo);
                    
                    if (colega == null) {
                        System.out.println("Usuario nao encontrado.");
                    } else {
                        // CHAMADA P2P DIRETA (Sem passar pelo servidor)
                        colega.receberMensagem("[P2P de " + nome + "]: " + msg);
                        System.out.println("(Enviado secreto para " + alvo + ")");
                    }
                } else {
                    servidor.broadcast(nome, input);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}