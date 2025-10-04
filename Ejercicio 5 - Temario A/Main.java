import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simulador de Procesos");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        frame.add(new JScrollPane(textArea));
        frame.setVisible(true);

        Proceso proceso1 = new ProcesoCPU();
        Proceso proceso2 = new ProcesoIO();
        Proceso proceso3 = new Daemons();

       
        proceso1.Ejecutar();
        proceso2.Ejecutar();
        proceso3.Ejecutar();

    
        textArea.append("Ejecutando: " + proceso1.getProceso() + "\n");
        textArea.append("Ejecutando: " + proceso2.getProceso() + "\n");
        textArea.append("Ejecutando: " + proceso3.getProceso() + "\n");
    }
}
