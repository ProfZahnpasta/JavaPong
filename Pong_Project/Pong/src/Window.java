import javax.swing.JFrame;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.Graphics2D;

public class Window extends JFrame implements Runnable {

    public Graphics2D g2;
    public KL keyListener = new KL();
    public Rect playerOne;
    Rect playerTwo;
    Rect ball;
    Ball ball_movement;

    public PlayerController playerController1;
    public PlayerController playerController2;

    public Window() {
        this.setSize(Constants.SCREEN_WIDTH,Constants.SCREEN_HEIGHT);
        this.setTitle(Constants.TITLE);
        this.setResizable(false);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.addKeyListener(keyListener);
        Constants.TOOLBAR_HEIGHT = this.getInsets().top;
        Constants.INSETS_BOTTOM_HEIGHT = this.getInsets().bottom;

        playerOne = new Rect(Constants.HZ_PADDING,40,Constants.PADDLE_WIDTH,Constants.PADDLE_HEIGHT, Constants.PADDLE_COLOR);
        playerController1 = new PlayerController(playerOne, keyListener);
        playerTwo = new Rect(Constants.SCREEN_WIDTH - Constants.PADDLE_WIDTH - Constants.HZ_PADDING, 40, Constants.PADDLE_WIDTH,Constants.PADDLE_HEIGHT, Constants.PADDLE_COLOR);
        playerController2 = new PlayerController(playerTwo, keyListener);
        ball = new Rect(Constants.SCREEN_WIDTH / 2, Constants.SCREEN_HEIGHT / 2, Constants.BALL_HEIGHT ,Constants.BALL_HEIGHT, Constants.BALL_COLOR);
        ball_movement = new Ball(ball, playerOne, playerTwo);
    }

    public void update (double dt) {
        Image dbImage = createImage(getWidth(), getHeight());
        Graphics dbg = dbImage.getGraphics();
        this.draw(dbg);

        Graphics g = this.getGraphics();
        g.drawImage(dbImage, 0, 0, this);
        g.dispose();

        // System.out.println(1 / dt + " fps");

        playerController1.update(dt);
        playerController2.update(dt);
        ball_movement.update(dt);



        /* if (keyListener.isKeyPressed(KeyEvent.VK_UP)) {
            System.out.println("Up Arrow Pressed");
        } else if (keyListener.isKeyPressed(KeyEvent.VK_DOWN)) {
            System.out.println("Down Arrow Pressed");
        } */
    }

    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D)g;
        g2.setColor(Color.BLACK);
        g2.fillRect(0,0, Constants.SCREEN_WIDTH, Constants.SCREEN_HEIGHT);

        playerOne.draw(g2);
        playerTwo.draw(g2);
        ball.draw(g2);
        ball_movement.render(g2);
    }

    public void run() {
        double lastFrameTime = 0.0d;
        while (true) {
            double time = Time.getTime();
            double deltaTime = time - lastFrameTime;
            lastFrameTime = time;

            update(deltaTime);


        }
    }
}
