package AAC;
import javax.swing.JOptionPane;
public class main {

    public static void main(String[] args) {
     
        String inputA = JOptionPane.showInputDialog(null, "Me dê o 1º número:");
        int A = Integer.parseInt(inputA);

        String inputB = JOptionPane.showInputDialog(null, "Me dê o 2º número:");
        int B = Integer.parseInt(inputB);

      
        if (A > B) {
            int C = A - B;
            JOptionPane.showMessageDialog(null, "A diferença (A +   - B) é: " + C);
        } else if (B > A) {
            int C = B - A;
            JOptionPane.showMessageDialog(null, "A diferença (B - A) é: " + C);
        } else {
            JOptionPane.showMessageDialog(null, "Os números são iguais! A diferença é 0.");
        }
    }
}