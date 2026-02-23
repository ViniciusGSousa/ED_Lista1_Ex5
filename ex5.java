import javax.swing.JOptionPane;

public class ex5 {

    public static void main(String[] args) {

    	int num;
		num = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero inteiro: "));

        if (num <= 0) 
        {
            System.out.println("Digite um número inteiro positivo.");
        } 
        else 
        {
            double resultado = somatoria(num);
            System.out.println("Resultado da somatória S = " + resultado);
        }
    }

    public static double somatoria(int n) 
    {
        /*
         * CONDIÇÃO DE PARADA:
         * Quando n == 1, retorna 1 e encerra a recursão.
         */
   
        if (n == 1) 
        {
            return 1;
        }

        /*
         * RELAÇÃO DE CHAMADA DOS PASSOS:
         * O valor atual é a soma acumulada até (n - 1)
         * mais o termo 1 dividido por n.
         */

        return somatoria(n - 1) + (1 / (double) n);
    }
}