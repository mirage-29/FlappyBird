import java.awt.*;
import java.awt.RenderingHints.Key;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.Random;

public class flappybird extends JPanel implements ActionListener, KeyListener {
    int boardwidth = 360;
    int boardheight = 640;

    // Images
    Image backgroundImage;
    Image toppipeImage;
    Image bottompipeImage;
    Image birdImage;

    // Bird
    int birdx = boardwidth / 8;
    int birdy = boardheight / 2;
    int birdwidth = 34;
    int birdheight = 24;

    class Bird {
        int x = birdx;
        int y = birdy;
        int width = birdwidth;
        int height = birdheight;
        Image birdImage;

        Bird(Image img) {
            birdImage = img;
        }

    }

    // Game Logic
    Bird bird;
    int velocityY = 0;
   int gravity = 1;

    Timer gameloop;

    flappybird() {
        JFrame frame = new JFrame("Flappy Bird");
        setPreferredSize(new Dimension(boardwidth, boardheight));
        setFocusable(true);
        addKeyListener(this);

        // Image loading
        backgroundImage = new ImageIcon(getClass().getResource("/flappybirdbg.png")).getImage();
        toppipeImage = new ImageIcon(getClass().getResource("/toppipe.png")).getImage();
        bottompipeImage = new ImageIcon(getClass().getResource("/bottompipe.png")).getImage();
        birdImage = new ImageIcon(getClass().getResource("/flappybird.png")).getImage();

        // Bird
        bird = new Bird(birdImage);

        // Game Timer
        gameloop = new Timer(1000 / 60, this);
        gameloop.start();

    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {

        g.drawImage(backgroundImage, 0, 0, boardwidth, boardheight, null);
        g.drawImage(bird.birdImage, bird.x, bird.y, bird.width, bird.height, null);
    }

    public void move() {
        // Bird movement
        velocityY += gravity;
        bird.y += velocityY;
        bird.y = Math.max(bird.y, 0);
        bird.y = Math.min(bird.y, boardheight - bird.height-2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            velocityY = -9;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
velocityY = -9;
    }
}