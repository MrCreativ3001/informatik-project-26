package de.informatik.project.client.game;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.Nullable;

import de.informatik.project.client.Assets;
import de.informatik.project.client.GameScene;
import de.informatik.project.client.Utils;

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

    public void move(GameScene scene, float moveX, float moveY) {
        this.x += tryMoveX(scene, moveX);
        this.y += tryMoveY(scene, moveY);
    }

    private float tryMoveX(GameScene scene, float moveX) {
        if (moveX == 0) {
            return moveX;
        }

        for (GameObject obj : scene.objects()) {
            if (obj == this) {
                continue;
            }
            if (!obj.hasCollisions()) {
                continue;
            }

            if (!Utils.isColliding(y, height, obj.getY(), obj.getHeight())) {
                continue;
            }

            if (moveX > 0) {
                float objCollision = obj.getX();

                boolean wasOver = this.x + this.width >= objCollision;
                boolean isOver = this.x + this.width + moveX >= objCollision;

                if (!wasOver && isOver) {
                    moveX -= this.x + this.width - objCollision + 0.5f;
                }
            } else {
                float objCollision = obj.getX() + obj.getWidth();

                boolean wasOver = this.x <= objCollision;
                boolean isOver = this.x + moveX <= objCollision;

                if (!wasOver && isOver) {
                    moveX -= this.x - objCollision - 0.5f;
                }
            }
        }

        return moveX;
    }

    private float tryMoveY(GameScene scene, float moveY) {
        if (moveY == 0) {
            return moveY;
        }

        for (GameObject obj : scene.objects()) {
            if (obj == this) {
                continue;
            }
            if (!obj.hasCollisions()) {
                continue;
            }

            if (!Utils.isColliding(x, width, obj.getX(), obj.getWidth())) {
                continue;
            }

            if (moveY > 0) {
                float objCollision = obj.getY();

                boolean wasOver = this.y + this.height >= objCollision;
                boolean isOver = this.y + this.height + moveY >= objCollision;

                if (!wasOver && isOver) {
                    moveY -= this.y + this.height - objCollision + 0.5f;
                }
            } else {
                float objCollision = obj.getY() + obj.getHeight();

                boolean wasOver = this.y <= objCollision;
                boolean isOver = this.y + moveY <= objCollision;

                if (!wasOver && isOver) {
                    moveY -= this.y - objCollision - 0.5f;
                }
            }
        }

        return moveY;
    }

    public boolean isCollidingWith(GameObject other) {
        return Utils.isColliding(getX(), getWidth(), other.getX(), other.getHeight())
                && Utils.isColliding(getY(), getHeight(), other.getY(), other.getHeight());
    }

    @SuppressWarnings("unchecked")
    public <T extends GameObject> List<T> allCollisionsWith(GameScene scene, Class<T> clazz) {
        List<T> collisions = new ArrayList<>();
        for (GameObject obj : scene.objects()) {
            if (!clazz.isInstance(obj)) {
                continue;
            }

            if (isCollidingWith(obj)) {
                collisions.add((T) obj);
            }
        }

        return collisions;
    }

    public boolean tryDamage(GameScene scene, @Nullable GameObject obj, float damage) {

        return false;
    }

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

    public boolean hasCollisions() {
        return true;
    }
}
