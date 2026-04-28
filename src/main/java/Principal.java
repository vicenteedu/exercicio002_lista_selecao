
import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {
        double preco = Double.parseDouble(JOptionPane.showInputDialog("Digite um preço: "));
        if (preco>10){
            preco = preco * 0.9;
            JOptionPane.showMessageDialog(null,"O valor com o desconto é: " + preco );
        }else{
            JOptionPane.showMessageDialog(null,"Não tem desconto para esse preço :( ");
        }
    }
}
