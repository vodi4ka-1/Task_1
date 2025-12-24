import java.awt.*;

public class SparkleParticle implements DrawableObject {
    private float x;
    private float y;
    private float speedX;
    private float speedY;
    private Color color;
    private float life;
    private float maxLife;

    public SparkleParticle(float x, float y) {
        this.x = x;
        this.y = y;
        this.speedX = (float)(Math.random() - 0.5) * 8;
        this.speedY = (float)(Math.random() - 0.5) * 8;
        this.color = new Color(255, 255, 200);
        this.maxLife = 20 + (float)Math.random() * 30;
        this.life = maxLife;
    }

    @Override
    public void draw(Graphics gr) {
        if (life <= 0) return;

        Graphics2D g = (Graphics2D) gr;

        float alpha = life / maxLife;
        int size = (int)(5 * alpha);

        g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)(255 * alpha)));
        g.fillOval((int)x - size/2, (int)y - size/2, size, size);

        // Свечение
        g.setColor(new Color(255, 255, 200, (int)(100 * alpha)));
        g.fillOval((int)x - size, (int)y - size, size * 2, size * 2);
    }

    @Override
    public void animate(int tick) {
        if (life <= 0) return;

        // Движение
        x += speedX;
        y += speedY;

        // Замедление
        speedX *= 0.95;
        speedY *= 0.95;

        // Уменьшение жизни
        life -= 1;
    }

    public boolean isAlive() {
        return life > 0;
    }
}