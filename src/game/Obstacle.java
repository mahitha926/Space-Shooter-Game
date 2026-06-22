package game;

import java.awt.Graphics;

/**
 * Obstacle class, obstacles the spaceship has to shoot and can kill the ship
 * 
 * @author Vidhu Sampath and Mahitha
 */
public class Obstacle extends Polygon implements Moveable {
	private double speed;
	private boolean active;
	private Explosion explosion;

	/**
	 * constructor for obstacle.
	 * 
	 * @param shape    shape array for the bullet
	 * @param position starting position
	 * @param rotation starting rotation
	 */
	public Obstacle(Point[] shape, Point position, double rotation) {
		super(shape, position, rotation);
		speed = 2;
		active = true;
		explosion = new Explosion();
	}

	/**
	 * pushes obstacle down the screen
	 */
	public void move() {
		if (active == true) {
			position.y = position.y + speed;
			rotate(3);
		} else {
			explosion.tick();
//if obstacle exploded, respawn it off screen
			if (explosion.isFinished() == true) {
				position.y = 2000;
			}
		}
	}

	/**
	 * Draws obstacles and explosions
	 * 
	 * @param brush The graphics brush used to draw
	 */
	public void paint(Graphics brush) {
		if (active == true) {
			Point[] points = getPoints();
			int[] xPoints = new int[points.length];
			int[] yPoints = new int[points.length];
			for (int i = 0; i < points.length; i = i + 1) {
				xPoints[i] = (int) points[i].x;
				yPoints[i] = (int) points[i].y;
			}
			brush.drawPolygon(xPoints, yPoints, points.length);
		} else {
			explosion.paint(brush);
		}
	}

	/**
	 * destroys obstacles
	 */
	public void destroy() {
		active = false;
		explosion.start(position.x, position.y);
	}

	/**
	 * active getter
	 * 
	 * @return true if obstacle is active, otherwise false
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * checks if obstacle off screen
	 * 
	 * @param height screen height
	 * @return true if obstacle is off the screen, otherwise false
	 */
	public boolean isOffScreen(int height) {
		if (position.y > height) {
			return true;
		}
		return false;
	}

	/**
	 * respawns obstacle back to top of screen
	 * 
	 * @param x The respawn x coordinate
	 */
	public void respawn(double x) {
		position.x = x;
		position.y = 0;
		active = true;
	}

	/**
	 * explosion inner class
	 */
	public class Explosion {
		private double x;
		private double y;
		private int timer;

		public Explosion() {
			timer = 0;
		}

		/**
		 * starts the explosion
		 * 
		 * @param startX x coordinate explosion
		 * @param startY y coordinate explosion
		 */
		public void start(double startX, double startY) {
			x = startX;
			y = startY;
			timer = 10;
		}

		/**
		 * lowers the timer
		 */
		public void tick() {
			if (timer > 0) {
				timer = timer - 1;
			}
		}

		/**
		 * explosion finished getter
		 * 
		 * @return true if the explosion timer finished, otherwise false
		 */
		public boolean isFinished() {
			if (timer == 0) {
				return true;
			}
			return false;
		}

		/**
		 * draws the explosion
		 * 
		 * @param brush The graphics brush used to draw
		 */
		public void paint(Graphics brush) {
			if (timer > 0) {
				brush.drawOval((int) x - 10, (int) y - 10, 20, 20);
			}
		}
	}
}
