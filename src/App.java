import javax.swing.*;
public class App {
    public static void main(String[] args) throws Exception {
                              
        int boardwidth = 360;
        int boardheight = 640; 

        JFrame frame = new JFrame("Flappy Bird"); 
       
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(boardwidth, boardheight);
        flappybird game = new flappybird();
        frame.add(game);
        frame.pack();
        frame.setBounds(0, 0, boardwidth, boardheight);      
        game.requestFocus();
         frame.setVisible(true);

        
    }
}
                                                                             