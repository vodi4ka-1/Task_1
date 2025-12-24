import java.awt.*;

public class Firefly implements DrawableObject {
    private float x;
    private float y;
    private float speedX;
    private float speedY;
    private Color glowColor;
    private float glowPhase;
    private float size;
    private boolean active;

    public Firefly(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.speedX = (float)(Math.random() - 0.5) * 2;
        this.speedY = (float)(Math.random() - 0.5) * 2;
        this.glowColor = getRandomGlowColor();
        this.glowPhase = (float)(Math.random() * Math.PI * 2);
        this.size = 3 + (float)Math.random() * 4;
        this.active = true;
    }

    private Color getRandomGlowColor() {
        int type = (int)(Math.random() * 3);
        switch (type) {
            case 0: return new Color(200, 255, 150); // Светло-зеленый
            case 1: return new Color(150, 220, 255); // Голубой
            default: return new Color(255, 220, 150); // Желтый
        }
    }

    @Override
    public void draw(Graphics gr) {
        if (!active) return;

        Graphics2D g = (Graphics2D) gr;

        // Мерцание светлячка
        float glowIntensity = 0.5f + 0.5f * (float)Math.sin(glowPhase);
        int currentSize = (int)(size * (0.8f + glowIntensity * 0.4f));

        // Внешнее свечение
        g.setColor(new Color(glowColor.getRed(), glowColor.getGreen(), glowColor.getBlue(),
                (int)(100 * glowIntensity)));
        g.fillOval((int)x - currentSize, (int)y - currentSize, currentSize * 2, currentSize * 2);

        // Ядро светлячка
        g.setColor(new Color(glowColor.getRed(), glowColor.getGreen(), glowColor.getBlue(),
                (int)(255 * glowIntensity)));
        g.fillOval((int)x - currentSize/2, (int)y - currentSize/2, currentSize, currentSize);
    }

    @Override
    public void animate(int tick) {
        if (!active) return;

        // Движение светлячка
        x += speedX;
        y += speedY;

        // Случайное изменение направления
        if (Math.random() < 0.02) {
            speedX += (Math.random() - 0.5) * 0.5;
            speedY += (Math.random() - 0.5) * 0.5;
        }

        // Ограничение скорости
        float speed = (float)Math.sqrt(speedX * speedX + speedY * speedY);
        if (speed > 3) {
            speedX = speedX * 3 / speed;
            speedY = speedY * 3 / speed;
        }

        // Отскок от границ
        if (x < 0 || x > 1200) speedX *= -1;
        if (y < 100 || y > 700) speedY *= -1;

        // Мерцание
        glowPhase += 0.2f;
    }
}