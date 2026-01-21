
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;    
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class ChatServidor extends UnicastRemoteObject implements IChatServidor {

    // Mapa para guardar Nome -> Objeto Remoto do Cliente
    private Map<String, IChatCliente> clientesOnline;

    protected ChatServidor() throws RemoteException {
        super();
        clientesOnline = new HashMap<>();
    }

    @Override
    public synchronized boolean login(String nome, IChatCliente clienteStub) throws RemoteException {
        if (clientesOnline.containsKey(nome)) return false;
        
        clientesOnline.put(nome, clienteStub);
        System.out.println(">>> " + nome + " entrou no servidor.");
        return true;
    }

    @Override
    public synchronized List<String> listarUsuarios() throws RemoteException {
        return new ArrayList<>(clientesOnline.keySet());
    }

    @Override
    public synchronized IChatCliente buscarCliente(String nome) throws RemoteException {
        // Retorna o objeto remoto do cliente alvo para permitir P2P direto
        return clientesOnline.get(nome);
    }

    @Override
    public synchronized void broadcast(String remetente, String mensagem) throws RemoteException {
        System.out.println("(Broadcast) " + remetente + ": " + mensagem);
        for (IChatCliente c : clientesOnline.values()) {
            try {
                c.receberMensagem("[" + remetente + " para todos]: " + mensagem);
            } catch (RemoteException e) {
                // Cliente caiu, ignorar por enquanto
            }
        }
    }

    public static void main(String[] args) {
        try {
            // Cria o registro na porta 1099 automaticamente
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("ServidorChat", new ChatServidor());
            System.out.println("=== SERVIDOR RMI NO AR ===");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}