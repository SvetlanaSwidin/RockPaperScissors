import javax.swing.*;

public class App {
    public static void main(String[] args) {
    //SwindUtilities.invokeLater() is used to allow our GUI to be created and updated in a thread-safe manner.
    SwingUtilities.invokeLater(new Runnable(){

        public void run(){
            //instance a YanQuenPonGUI object
          YanQuenPonGUI PiedraPapelTijera = new YanQuenPonGUI();

          //display the GUI
            PiedraPapelTijera.setVisible(true);

            }
        });
    }
}