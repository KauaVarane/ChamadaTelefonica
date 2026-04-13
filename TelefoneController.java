package Controller;

import javax.swing.JOptionPane;
import Lib.FilaGenerica.Fila;

public class TelefoneController {
	
	public void insereLigacao(Fila<String> f, String numeroTelefone) {
		f.insert(numeroTelefone);
	}
	
	public void consultaLigacoes(Fila<String> f){
		String a = "";
		if(f.isEmpty()) {
			JOptionPane.showMessageDialog(null,"Lista vazia");
		} else {
			while (!f.isEmpty()){	
				try {
					a = a + "Tel: " + f.remove() +"\n";
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			JOptionPane.showMessageDialog(null, a);
		}
	}

}