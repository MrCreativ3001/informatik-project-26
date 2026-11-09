package de.informatik.project.client.game;

import java.awt.Graphics2D;

import de.informatik.project.client.Assets;
import de.informatik.project.client.GameScene;

public abstract class GameObject {

    protected float x;
    protected float y;
    protected float width;
    protected float height;

    public GameObject(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract void update(GameScene scene, float deltaSeconds);

    public abstract void draw(Graphics2D g, Assets assets);

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }
}
