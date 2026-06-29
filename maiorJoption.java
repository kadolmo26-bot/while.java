import javax.swing.JOptionPane;

public class maiorJoption {
    public static void main(String[] args) {
        int maior = Integer.MIN_VALUE;

        for (int i = 1; i <= 5; i++) {
            String input = JOptionPane.showInputDialog("Digite o" + i + "°número: ");

            if (input != null) {
                int numero = Integer.parseInt(input);

                if (numero > maior) {
                    maior = numero;
                }
            }
        }
        JOptionPane.showMessageDialog(null, "Maior número digitado: " + maior);

    }
}
