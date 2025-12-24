import java.awt.*;

public class Tree implements DrawableObject {
    private int x;
    private int y;
    private int trunkWidth;
    private int trunkHeight;
    private int crownSize;
    private Color trunkColor;
    private Color leavesColor;
    private float sway;

    public Tree(int x, int y, int trunkWidth, int trunkHeight, int crownSize) {
        this.x = x;
        this.y = y;
        this.trunkWidth = trunkWidth;
        this.trunkHeight = trunkHeight;
        this.crownSize = crownSize;
        this.trunkColor = new Color(101, 67, 33);
        this.leavesColor = new Color(20, 80, 40);
    }

    @Override
    public void draw(Graphics gr) {
        Graphics2D g = (Graphics2D) gr;

        // Ствол с текстурой
        g.setColor(trunkColor);
        g.fillRect(x + (int)sway, y, trunkWidth, trunkHeight);

        // Текстура ствола
        g.setColor(trunkColor.darker());
        for (int i = 0; i < trunkHeight; i += 10) {
            g.drawLine(x + (int)sway, y + i, x + trunkWidth + (int)sway, y + i);
        }

        // Крона с градиентом
        GradientPaint crownGradient = new GradientPaint(
                x - crownSize/2, y - crownSize/2, new Color(30, 100, 50),
                x + crownSize/2, y + crownSize/2, new Color(15, 60, 25)
        );
        g.setPaint(crownGradient);
        g.fillOval(x - crownSize/2 + (int)(sway * 2), y - crownSize/2, crownSize, crownSize);

        // Детали кроны
        g.setColor(new Color(40, 120, 60, 100));
        g.fillOval(x - crownSize/3 + (int)(sway * 2), y - crownSize/3, crownSize/2, crownSize/2);
        g.fillOval(x + crownSize/6 + (int)(sway * 2), y - crownSize/4, crownSize/3, crownSize/3);
    }

    @Override
    public void animate(int tick) {
        // Плавное покачивание от ветра
        sway = (float) Math.sin(tick * 0.03) * 3;
    }
}