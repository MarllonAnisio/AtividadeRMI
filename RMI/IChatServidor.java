import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

interface IChatServidor extends Remote {
    // Retorna true se login OK, false se nome já existe
    boolean login(String nome, IChatCliente clienteStub) throws RemoteException;
    
    // Lista usuários para o cliente saber quem chamar
    List<String> listarUsuarios() throws RemoteException;
    
    // O PULO DO GATO P2P: O cliente pede o STUB de outro cliente
    IChatCliente buscarCliente(String nome) throws RemoteException;
    
    // Broadcast: Mensagem para a sala toda
    void broadcast(String remetente, String mensagem) throws RemoteException;
}