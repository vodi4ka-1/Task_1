import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<DrawableObject> list = initList();

        MainWindow window = new MainWindow(list);
        window.setTitle("Волшебный лес - кликайте чтобы создавать светлячков!");
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setSize(1200, 800);
        window.setVisible(true);
    }

    static List<DrawableObject> initList() {
        List<DrawableObject> list = new ArrayList<>();

        // Волшебный лес
        list.add(new MagicalForest(1200, 800));

        // Деревья
        list.add(new Tree(150, 400, 40, 300, 180));
        list.add(new Tree(350, 350, 35, 350, 220));
        list.add(new Tree(600, 380, 45, 320, 200));
        list.add(new Tree(850, 360, 38, 340, 190));
        list.add(new Tree(1050, 390, 42, 310, 210));

        // Волшебные цветы
        list.add(new MagicalFlower(200, 600, 120, new Color(255, 150, 200))); // Розовый
        list.add(new MagicalFlower(400, 580, 100, new Color(150, 200, 255))); // Голубой
        list.add(new MagicalFlower(700, 620, 140, new Color(200, 255, 150))); // Зеленый
        list.add(new MagicalFlower(900, 590, 110, new Color(255, 200, 100))); // Оранжевый
        list.add(new MagicalFlower(1100, 610, 130, new Color(200, 150, 255))); // Фиолетовый

        // Начальные светлячки
        list.add(new Firefly(300, 300));
        list.add(new Firefly(500, 400));
        list.add(new Firefly(800, 350));

        return list;
    }
}