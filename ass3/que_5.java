package ass3;

//notepad

import java.awt.*;
public class que_5 {
    public static void main(String[] args) {
        Frame f = new Frame("Menu Example");

        MenuBar mb = new MenuBar();

        Menu file = new Menu("File");
        file.add(new MenuItem("Open"));
        file.add(new MenuItem("Close"));
        file.add(new MenuItem("Save"));
        file.add(new MenuItem("Exit"));

        Menu edit = new Menu("Edit");
        edit.add(new MenuItem("Copy"));
        edit.add(new MenuItem("Cut"));
        edit.add(new MenuItem("Paste"));

        Menu view = new Menu("View");
        view.add(new MenuItem("Show Tab"));
        view.add(new MenuItem("Show Ruler"));

        mb.add(file);
        mb.add(edit);
        mb.add(view);

        f.setMenuBar(mb);
        f.setSize(400, 300);
        f.setVisible(true);
    }
}
