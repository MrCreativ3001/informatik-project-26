package de.informatik.project.client;

import java.awt.Dimension;

import javax.swing.JPanel;

public abstract class Scene extends JPanel {
    public abstract void destroy();

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(Consts.WINDOW_WIDTH, Consts.WINDOW_HEIGHT);
    }
}
