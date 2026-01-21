import java.awt.event.KeyEvent;

public class PlayerController {
    public Rect rect;
    public KL keyListener;

    public PlayerController(Rect rect, KL keyListener) {
        this.rect = rect;
        this.keyListener = keyListener;
    }

    public void update(double dt) {
        if (rect.x < Constants.SCREEN_WIDTH / 2) {
            if (keyListener.isKeyPressed(KeyEvent.VK_S)) {
                if ((rect.y + Constants.PADDLE_MOVING_SPEED * dt) + rect.height < Constants.SCREEN_HEIGHT - Constants.INSETS_BOTTOM_HEIGHT) {
                    this.rect.y += Constants.PADDLE_MOVING_SPEED * dt;
                }
            }
            if (keyListener.isKeyPressed(KeyEvent.VK_W))  {
                if (rect.y - Constants.PADDLE_MOVING_SPEED * dt > Constants.TOOLBAR_HEIGHT) {
                    this.rect.y -= Constants.PADDLE_MOVING_SPEED * dt;
                }

            }
        } else if (rect.x > Constants.SCREEN_WIDTH / 2) {
            if (keyListener.isKeyPressed(KeyEvent.VK_DOWN)) {
                if ((rect.y + Constants.PADDLE_MOVING_SPEED * dt) + rect.height < Constants.SCREEN_HEIGHT - Constants.INSETS_BOTTOM_HEIGHT) {
                    this.rect.y += Constants.PADDLE_MOVING_SPEED * dt;
                }
            }
            if (keyListener.isKeyPressed(KeyEvent.VK_UP))  {
                if (rect.y - Constants.PADDLE_MOVING_SPEED * dt > Constants.TOOLBAR_HEIGHT) {
                    this.rect.y -= Constants.PADDLE_MOVING_SPEED * dt;
                }

            }
        }
    }
}




