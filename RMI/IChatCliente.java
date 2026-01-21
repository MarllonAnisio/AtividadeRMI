
import java.rmi.Remote;
import java.rmi.RemoteException;   

interface IChatCliente extends Remote {
    void receberMensagem(String mensagem) throws RemoteException;
}
