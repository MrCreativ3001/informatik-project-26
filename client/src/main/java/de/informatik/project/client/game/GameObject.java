package de.informatik.project.client.game;

import java.awt.Graphics;

import de.informatik.project.client.Assets;
import de.informatik.project.client.GameScene;

public abstract class GameObject {
    public abstract void update(GameScene scene, float deltaSeconds);

    public abstract void draw(Graphics g, Assets assets);
}
