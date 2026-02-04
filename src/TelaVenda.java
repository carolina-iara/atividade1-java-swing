import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaVenda extends JFrame {

    private JTextField txtValor;
    private JButton btnCalcular;

    public TelaVenda() {
        setTitle("Venda");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblValor = new JLabel("Valor da venda:");
        lblValor.setBounds(20, 20, 100, 25);
        add(lblValor);

        txtValor = new JTextField();
        txtValor.setBounds(130, 20, 120, 25);
        add(txtValor);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(90, 60, 100, 30);
        add(btnCalcular);

        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcular();
            }
        });

        setVisible(true);
    }

    private void calcular() {
        try {
            double valor = Double.parseDouble(txtValor.getText());

            if (valor <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Informe um valor válido",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double valorFinal = valor;

            if (valor > 500) {
                String descontoTxt = JOptionPane.showInputDialog(
                        this,
                        "Informe o percentual de desconto:"
                );

                if (descontoTxt != null && !descontoTxt.isEmpty()) {
                    double desconto = Double.parseDouble(descontoTxt);
                    valorFinal = valor - (valor * desconto / 100);
                }
            }

            JOptionPane.showMessageDialog(this,
                    "Valor final: R$ " + String.format("%.2f", valorFinal));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Digite apenas números",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new TelaVenda();
    }
}
