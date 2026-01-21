import java.awt.*;

public class Ball {
    public Rect rect;
    public Rect leftPaddle, rightPaddle;

    //velocity:
    private double vy;
    private double vx;

    private int leftScore = 0;
    private int rightScore = 0;

    private double speedMultiplier = 1.0;

    public Ball(Rect rect, Rect leftPaddle, Rect rightPaddle) {
        this.rect = rect;
        this.leftPaddle = leftPaddle;
        this.rightPaddle = rightPaddle;

        resetBall();
    }

    private void resetBall() {
        this.rect.x = Constants.SCREEN_WIDTH / 2.0 - this.rect.width / 2.0;
        this.rect.y = Constants.SCREEN_HEIGHT / 2.0 - this.rect.height / 2.0;

        speedMultiplier = 1.0;
        double angle = Math.toRadians(45);
        this.vx = -Math.cos(angle) * Constants.BALL_MOVING_SPEED * speedMultiplier;
        this.vy = -Math.sin(angle) * Constants.BALL_MOVING_SPEED * speedMultiplier;
    }

    public double calculateNewVelocityAngle(Rect paddle) {
        double relativeIntersectY = (paddle.y + (paddle.height / 2.0)) - (this.rect.y + (this.rect.height / 2.0));
        double normalIntersectY = relativeIntersectY / (paddle.height / 2.0);
        double theta = normalIntersectY * Constants.MAX_ANGLE;

        return Math.toRadians(theta);
    }

    public int getLeftScore() {
        return leftScore;
    }

    public int getRightScore() {
        return rightScore;
    }

    public double getSpeedMultiplier() {
        return speedMultiplier;
    }

    public void render(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 48));

        String scoreText = leftScore + " : " + rightScore;
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(scoreText);
        g2d.drawString(scoreText, (int)(Constants.SCREEN_WIDTH / 2.0 - textWidth / 2.0), 80);
    }

    public void update(double dt) {

        if (vy > 0) {
            if (this.rect.y + this.rect.height > Constants.SCREEN_HEIGHT) {
                //if touch bottom
                this.vy *= -1;
            }
        } else if (vy < 0) {
            if (this.rect.y < Constants.TOOLBAR_HEIGHT) {
                //if touch upper ceiling
                this.vy *= -1;
            }
        }

        if (vx < 0) {
            //in left paddle range
            if (this.rect.x <= this.leftPaddle.x + this.leftPaddle.width &&  this.rect.x + this.rect.width >= this.leftPaddle.x &&
                    this.rect.y >= this.leftPaddle.y && this.rect.y <= this.leftPaddle.y + this.leftPaddle.height) {
                //hit paddle
                speedMultiplier += 0.1;
                double theta = calculateNewVelocityAngle(leftPaddle);
                double newVx = Math.abs((Math.cos(theta)) * Constants.BALL_MOVING_SPEED * speedMultiplier);
                double newVy = (-Math.sin(theta)) * Constants.BALL_MOVING_SPEED * speedMultiplier;

                double oldSign = Math.signum(vx);
                this.vx = newVx * (-1 * oldSign);
                this.vy = newVy;
            } else if (this.rect.x + this.rect.width < this.leftPaddle.x) {
                //if behind left paddle
                rightScore++;
                System.out.println("Right player scored! Score: " + leftScore + " - " + rightScore);
                resetBall();
            }
        } else if  (vx > 0) {
            //in right paddle range
            if (this.rect.x <= this.rightPaddle.x + this.rightPaddle.width &&  this.rect.x + this.rect.width >= this.rightPaddle.x &&
                    this.rect.y >= this.rightPaddle.y && this.rect.y <= this.rightPaddle.y + this.rightPaddle.height) {
                //hit paddle
                speedMultiplier += 0.1;
                double theta = calculateNewVelocityAngle(rightPaddle);
                double newVx = Math.abs((Math.cos(theta)) * Constants.BALL_MOVING_SPEED * speedMultiplier);
                double newVy = (Math.sin(theta)) * Constants.BALL_MOVING_SPEED * speedMultiplier;

                double oldSign = Math.signum(vx);
                this.vx = newVx * (-1 * oldSign);
                this.vy = newVy;
            } else if (this.rect.x + this.rect.width > this.rightPaddle.x + this.rightPaddle.width) {
                //if behind right paddle
                leftScore++;
                System.out.println("Left player scored! Score: " + leftScore + " - " + rightScore);
                resetBall();
            }
        }

        //position = position + velocity
        //velocity = velocity + acceleration
        this.rect.x += vx * dt;
        this.rect.y += vy * dt;
    }
}