package game;

import java.awt.Graphics;

/**
 * Bullet class, shot from spaceship
 * 
 * @author Vidhu Sampath and Mahitha
 */
public class Bullet extends Polygon implements Moveable {
	private boolean active;
	private double speed;

	/**
	 * bullet constructor
	 * 
	 * @param shape    shape array for the bullet
	 * @param position starting position
	 * @param rotation starting rotation
	 */
	public Bullet(Point[] shape, Point position, double rotation) {
		super(shape, position, rotation);
		active = false;
		speed = 10;
	}

	/**
	 * pushes the bullet
	 */
	public void move() {
		if (active == true) {
			position.x = position.x + speed * Math.cos(Math.toRadians(rotation));
			position.y = position.y + speed * Math.sin(Math.toRadians(rotation));
		}
	}

	/**
	 * draws the bullet
	 * 
	 * @param brush The graphics brush used to draw
	 */
	public void paint(Graphics brush) {
		if (active == false) {
			return;
		}
		Point[] points = getPoints();
		int[] xPoints = new int[points.length];
		int[] yPoints = new int[points.length];
		for (int i = 0; i < points.length; i++) {
			xPoints[i] = (int) points[i].x;
			yPoints[i] = (int) points[i].y;
		}
		brush.fillPolygon(xPoints, yPoints, points.length);
	}

	/**
	 * activates and fires bullet
	 * 
	 * @param ship spaceship firing the bullet
	 */
	public void fireFrom(Spaceship ship) {
		position.x = ship.position.x;
		position.y = ship.position.y;
		rotation = ship.rotation;
		active = true;
	}

	/**
	 * deactivates bullet
	 */
	public void deactivate() {
		active = false;
		position.x = -100;
		position.y = -100;
	}

	/**
	 * active getter
	 * 
	 * @return true if bullet is active, otherwise false
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * deactivates bullet if goes off screen
	 * 
	 * @param width  screen width
	 * @param height screen height
	 */
	public void checkBounds(int width, int height) {
		if (position.x < 0) {
			deactivate();
		} else if (position.x > width) {
			deactivate();
		} else if (position.y < 0) {
			deactivate();
		} else if (position.y > height) {
			deactivate();
		}
	}
}
