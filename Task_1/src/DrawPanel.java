import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class DrawPanel extends JPanel implements ActionListener, MouseListener {
    private final Timer timer;
    private int ticksFromStart = 0;
    private final java.util.List<DrawableObject> objects = new ArrayList<>();

    public DrawPanel(final int timerDelay) {
        timer = new Timer(timerDelay, this);
        timer.start();
        addMouseListener(this);
        setBackground(new Color(10, 20, 40)); // Ночное небо леса
    }

    public void addDrawnObject(DrawableObject obj) {
        objects.add(obj);
    }

    @Override
    public void paint(final Graphics gr) {
        super.paint(gr);
        for (DrawableObject obj : objects) {
            obj.draw(gr);
        }
    }

    @Override
    public void actionPerformed(final ActionEvent e) {
        if (e.getSource() == timer) {
            repaint();
            ++ticksFromStart;

            for (DrawableObject obj : objects) {
                obj.animate(ticksFromStart);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // При клике создаем нового светлячка
        objects.add(new Firefly(e.getX(), e.getY()));
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}