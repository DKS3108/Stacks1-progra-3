import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel principal;
    private JTextField textCodigo;
    private JTextField textTitulo;
    private JTextArea textMensaje;
    private JButton btninsertar;
    private JTextArea textListar;

    Pila pila=new Pila();

    public Ventana() {
        btninsertar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int codigo=Integer.parseInt(textCodigo.getText());
                String titulo=textTitulo.getText();
                String mensaje=textMensaje.getText();
                Publicacion post=new Publicacion(codigo,titulo,mensaje);

                pila.push(post);

                textListar.setText(pila.toString());

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
