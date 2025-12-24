import java.awt.*;

public class MagicalForest implements DrawableObject {
    private final int width;
    private final int height;

    public MagicalForest(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics gr) {
        Graphics2D g = (Graphics2D) gr;

        // Градиентное ночное небо
        GradientPaint skyGradient = new GradientPaint(0, 0, new Color(10, 15, 50), 0, height/2, new Color(20, 30, 80));
        g.setPaint(skyGradient);
        g.fillRect(0, 0, width, height/2);

        // Градиентная земля
        GradientPaint groundGradient = new GradientPaint(0, height/2, new Color(10, 40, 20), 0, height, new Color(20, 60, 30));
        g.setPaint(groundGradient);
        g.fillRect(0, height/2, width, height/2);

        // Луна
        g.setColor(new Color(250, 250, 220));
        g.fillOval(900, 60, 70, 70);
        g.setColor(new Color(240, 240, 200, 100));
        g.fillOval(890, 50, 90, 90);

        // Далекие звезды
        g.setColor(new Color(255, 255, 255, 150));
        for (int i = 0; i < 50; i++) {
            int x = 50 + (int)(Math.random() * (width - 100));
            int y = 30 + (int)(Math.random() * 200);
            int size = 1 + (int)(Math.random() * 2);
            g.fillOval(x, y, size, size);
        }
    }

    @Override
    public void animate(int tick) {
        // Фон не анимируется
    }
}