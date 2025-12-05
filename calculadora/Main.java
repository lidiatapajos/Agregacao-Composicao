package calculadora;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        try {
            String n1Str = JOptionPane.showInputDialog(null, "Digite o primeiro número:");
            double n1 = Double.parseDouble(n1Str);

            String n2Str = JOptionPane.showInputDialog(null, "Digite o segundo número:");
            double n2 = Double.parseDouble(n2Str);

            Object[] opcoes = { "+", "-", "×", "÷" };
            int escolha = JOptionPane.showOptionDialog(
                    null,
                    "Escolha a operação:",
                    "Calculadora",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            double resultado = 0;

            switch (escolha) {
                case 0: 
                    resultado = n1 + n2;
                    break;
                case 1: 
                    resultado = n1 - n2;
                    break;
                case 2: 
                    resultado = n1 * n2;
                    break;
                case 3: 
                    if (n2 == 0) {
                        JOptionPane.showMessageDialog(null, "Erro: divisão por zero não rola!");
                        return;
                    }
                    resultado = n1 / n2;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Nenhuma operação selecionada.");
                    return;
            }

            JOptionPane.showMessageDialog(null, "Resultado: " + resultado);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valor inválido! Digita números de verdade, pfv.");
        }
    }
}
