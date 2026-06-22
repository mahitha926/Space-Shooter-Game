package game;

import java.awt.Graphics;

public class Spaceship extends Polygon implements Moveable {
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean upPressed;
    private int lives;
    private double speed;
    private Gun gun;
    private Runnable emergencyReset;

    public Spaceship(Point[] shape, Point position, double rotation) {
        super(shape, position, rotation);
        leftPressed = false;
        rightPressed = false;
        upPressed = false;
        lives = 3;
        speed = 4;
        gun = new Gun();

        emergencyReset = new Runnable() {
            public void run() {
                Spaceship.this.position.x = 400;
                Spaceship.this.position.y = 500;
                Spaceship.this.rotation = 270;
            }
        };
    }

    public void move() {
        if (leftPressed) {
            rotate(-6);
        }

        if (rightPressed) {
            rotate(6);
        }

        if (upPressed) {
            position.x += speed * Math.cos(Math.toRadians(rotation));
            position.y += speed * Math.sin(Math.toRadians(rotation));
        }

        gun.reduceCooldown();
    }

    public void paint(Graphics brush) {
        Point[] points = getPoints();
        int[] xPoints = new int[points.length];
        int[] yPoints = new int[points.length];

        for (int i = 0; i < points.length; i++) {
            xPoints[i] = (int) points[i].x;
            yPoints[i] = (int) points[i].y;
        }

        brush.drawPolygon(xPoints, yPoints, points.length);
    }

    public void wrap(int width, int height) {
        if (position.x < 0) {
            position.x = width;
        }
        if (position.x > width) {
            position.x = 0;
        }
        if (position.y < 0) {
            position.y = height;
        }
        if (position.y > height) {
            position.y = 0;
        }
    }

    public void setLeftPressed(boolean value) {
        leftPressed = value;
    }

    public void setRightPressed(boolean value) {
        rightPressed = value;
    }

    public void setUpPressed(boolean value) {
        upPressed = value;
    }

    public void loseLife() {
        if (lives > 0) {
            lives--;
        }
    }

    public int getLives() {
        return lives;
    }

    public void resetShip() {
        emergencyReset.run();
    }

    public Gun getGun() {
        return gun;
    }

    public class Gun {
        private int cooldown;
        private int maxCooldown;
        private Runnable cooldownReducer;

        public Gun() {
            cooldown = 0;
            maxCooldown = 12;

            cooldownReducer = () -> {
                if (cooldown > 0) {
                    cooldown--;
                }
            };
        }

        public boolean canShoot() {
            return cooldown == 0;
        }

        public void shoot() {
            cooldown = maxCooldown;
        }

        public void reduceCooldown() {
            cooldownReducer.run();
        }
    }
}