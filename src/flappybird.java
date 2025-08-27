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

    // Pipes
    int pipex = boardwidth;
    int pipey = 0;
    int pipewidth = 64;
    int pipeheight = 512;

    class Pipe {
        int x = pipex;
        int y = pipey;
        int width = pipewidth;
        int height = pipeheight;
        Image img;
        boolean passed = false;

        Pipe(Image img) {

            this.img = img;
        }
    }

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
    int velocityX = -3;
    int velocityY = 0;
    int gravity = 1;

    ArrayList<Pipe> pipes;
    Random rand = new Random();

    Timer gameloop;
    Timer PlacePipesTimer;
    double score = 0;
    boolean gameover = false;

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
        pipes = new ArrayList<Pipe>();

        // place pipes timer
        PlacePipesTimer = new Timer(1700, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placepipes();
            }
        });

        PlacePipesTimer.start();
        // Game Timer
        gameloop = new Timer(1000 / 60, this);
        gameloop.start();

    }

    public void placepipes() {
        int radompipey = (int) (pipey - pipeheight / 4 - Math.random() * (pipeheight / 2));
        int openingSpace = boardheight / 4;
        Pipe topPipe = new Pipe(toppipeImage);
        topPipe.y = radompipey;
        pipes.add(topPipe);

        Pipe bottomPipe = new Pipe(bottompipeImage);
        bottomPipe.y = topPipe.y + pipeheight + openingSpace;
        pipes.add(bottomPipe);

    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        // background
        g.drawImage(backgroundImage, 0, 0, boardwidth, boardheight, null);
        // bird
        g.drawImage(bird.birdImage, bird.x, bird.y, bird.width, bird.height, null);
        // pipes
        for (int i = 0; i < pipes.size(); i++) {
            Pipe pipe = pipes.get(i);
            g.drawImage(pipe.img, pipe.x, pipe.y, pipe.width, pipe.height, null);
            pipe.x += velocityX;
        }

        // score
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.BOLD, 32));
        if (gameover) {
            g.drawString("Game Over", boardwidth / 4, boardheight / 2);
            g.drawString("Score: " + (int) score, boardwidth / 3, boardheight / 2 + 50);
            g.drawString("Press F1 to Restart", boardwidth / 8, boardheight / 2 + 100);
        } else {
            g.drawString(String.valueOf((int) score), 10, 32);
        }
    }

    public void move() {
        // Bird movement
        velocityY += gravity;
        bird.y += velocityY;
        bird.y = Math.max(bird.y, 0);
        bird.y = Math.min(bird.y, boardheight - bird.height - 2);

        // pipes
        for (int i = 0; i < pipes.size(); i++) {
            Pipe pipe = pipes.get(i);
            pipe.x += velocityX;
            if (!pipe.passed && pipe.x + pipe.width < bird.x) {
                score += 0.5;
                pipe.passed = true;
                // System.out.println("Score: " + (int) score); - prints score after every pipe pass in terminal not needed
            }
            if (bird.y >= boardheight || checkcollision(bird, pipe)) {
                gameover = true;

            }
        }

    }

    public boolean checkcollision(Bird a, Pipe b) {
        return a.x < b.x + b.width &&
                a.x + a.width > b.x &&
                a.y < b.y + b.height &&
                a.y + a.height > b.y;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if (gameover) {
            gameloop.stop();
            PlacePipesTimer.stop();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            velocityY = -11;
        }
        if (gameover && e.getKeyCode() == KeyEvent.VK_F1) {
            bird.y = birdy;
            pipes.clear();
            score = 0;
            gameover = false;
            velocityY = 0;
            PlacePipesTimer.start();
            gameloop.start();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}