import java.awt.*;

public class MagicalFlower implements DrawableObject {
    private int x;
    private int y;
    private int stemHeight;
    private Color stemColor;
    private Color petalColor;
    private float bloom;
    private float glow;
    private float rotation;

    public MagicalFlower(int x, int y, int stemHeight, Color petalColor) {
        this.x = x;
        this.y = y;
        this.stemHeight = stemHeight;
        this.stemColor = new Color(80, 180, 80);
        this.petalColor = petalColor;
        this.bloom = (float) Math.random();
        this.glow = (float) (Math.random() * Math.PI * 2);
    }

    @Override
    public void draw(Graphics gr) {
        Graphics2D g = (Graphics2D) gr;

        // Стебель
        g.setColor(stemColor);
        g.fillRect(x - 2, y - stemHeight, 4, stemHeight);

        // Листья
        g.setColor(stemColor.brighter());
        int[] leafX = {x, x - 15, x - 5};
        int[] leafY = {y - stemHeight/2, y - stemHeight/2 - 10, y - stemHeight/2 + 10};
        g.fillPolygon(leafX, leafY, 3);

        // Цветок
        if (bloom > 0.3) {
            drawFlower(g);
        }
    }

    private void drawFlower(Graphics g) {
        int centerX = x;
        int centerY = y - stemHeight;
        int petalSize = (int)(20 * bloom);

        // Свечение цветка
        float glowIntensity = 0.7f + 0.3f * (float)Math.sin(glow);
        Color glowColor = new Color(
                petalColor.getRed(),
                petalColor.getGreen(),
                petalColor.getBlue(),
                (int)(50 * glowIntensity)
        );
        g.setColor(glowColor);
        g.fillOval(centerX - petalSize, centerY - petalSize, petalSize * 2, petalSize * 2);

        // Лепестки
        for (int i = 0; i < 6; i++) {
            double angle = rotation + i * Math.PI / 3;
            int petalX = centerX + (int)(Math.cos(angle) * petalSize);
            int petalY = centerY + (int)(Math.sin(angle) * petalSize);

            g.setColor(petalColor);
            g.fillOval(petalX - petalSize/2, petalY - petalSize/2, petalSize, petalSize);
        }

        // Центр цветка
        g.setColor(new Color(255, 220, 50));
        g.fillOval(centerX - petalSize/3, centerY - petalSize/3,
                (int)(petalSize/1.5), (int)(petalSize/1.5));
    }

    @Override
    public void animate(int tick) {
        // Медленное раскрытие цветка
        if (bloom < 1.0) {
            bloom += 0.005;
        }

        // Вращение цветка
        rotation = tick * 0.01f;

        // Мерцание свечения
        glow += 0.1f;
    }
}