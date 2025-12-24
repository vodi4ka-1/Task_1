import java.awt.*;

public interface DrawableObject {
    void draw(Graphics gr);
    void animate(int tick);
}