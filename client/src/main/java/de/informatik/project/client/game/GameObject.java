package de.informatik.project.client.game;

import java.awt.Graphics2D;

import de.informatik.project.client.Assets;
import de.informatik.project.client.GameScene;

public abstract class GameObject {
    public abstract void update(GameScene scene, float deltaSeconds);

    public abstract void draw(Graphics2D g, Assets assets);
}
