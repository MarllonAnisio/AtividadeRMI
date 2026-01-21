import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;

import java.rmi.RemoteException;
import java.util.Date;


public class Cliente {

	public static void main(String[] args) throws RemoteException, MalformedURLException, NotBoundException {
		
		String host = "127.0.0.1";
		
		if ( args.length == 1){
			host = args[0];
		}
		
		
		String nomeRemoto = "//" + host + "/Servidor";
		
		ServidorRemoto servidor = (ServidorRemoto) Naming.lookup(nomeRemoto);
		
		//escreve mensagem no servidor, chamando m�todo dele
		servidor.escreveMsg("Hello, fellows!!!!");
		
		//recebe a data de hoje do servidor, executando m�todo l� nele
		Date dataDeHoje = servidor.dataDeHoje();
		System.out.println("A data/hora do servidor �: " + dataDeHoje.toString());
	}

}
