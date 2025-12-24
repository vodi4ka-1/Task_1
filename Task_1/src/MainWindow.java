import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {
    private final DrawPanel panel;

    public MainWindow(List<DrawableObject> list) throws HeadlessException {
        panel = new DrawPanel(30); // Более плавная анимация
        initForestObjects(list);
        this.add(panel);
    }

    private void initForestObjects(List<DrawableObject> list) {
        for (DrawableObject obj : list) {
            panel.addDrawnObject(obj);
        }
    }
}