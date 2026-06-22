package game;

/*
CLASS: SuperSpaceShooter
DESCRIPTION: Extending Game, SuperSpaceShooter is all in the paint method.
NOTE: This class is the metaphorical "main method" of your program,
it is your control center.
* @author Vidhu Sampath and Mahitha
*/
import java.awt.*;
import java.awt.event.*;

class SuperSpaceShooter extends Game implements KeyListener {
	private Spaceship spaceship;
	private Bullet bullet;
	private Obstacle[] obstacles;
	private int score;
	private long startTime;

	/**
	 * Constructor sets up initial ship, bullet, obstacles, score, and time
	 */
	public SuperSpaceShooter() {
		super("SuperSpaceShooter!", 800, 600);
		Point[] shipShape = { new Point(0, 0), new Point(30, 15), new Point(0, 30) };
		Point[] bulletShape = { new Point(0, 0), new Point(8, 0), new Point(8, 8), new Point(0, 8) };
		Point[] obstacleShape = { new Point(0, 0), new Point(32, 0), new Point(32, 32), new Point(0, 32) };
		spaceship = new Spaceship(shipShape, new Point(400, 500), 270);
		bullet = new Bullet(bulletShape, new Point(-100, -100), 270);
		obstacles = new Obstacle[3];
		obstacles[0] = new Obstacle(obstacleShape, new Point(150, 50), 0);
		obstacles[1] = new Obstacle(obstacleShape, new Point(350, 120), 0);
		obstacles[2] = new Obstacle(obstacleShape, new Point(600, 200), 0);
		score = 0;
		startTime = System.currentTimeMillis();
		this.setFocusable(true);
		this.requestFocus();
		this.addKeyListener(this);
	}

	/**
	 * Draws the game
	 * 
	 * @param brush The graphics brush used to draw
	 */
	public void paint(Graphics brush) {
		brush.setColor(Color.black);
		brush.fillRect(0, 0, width, height);
		spaceship.move();
		spaceship.wrap(width, height);
		if (bullet.isActive()) {
			bullet.move();
			bullet.checkBounds(width, height);
		}
		for (int i = 0; i < obstacles.length; i++) {
			obstacles[i].move();
//checks if bullet hits obstacle
			if (obstacles[i].isActive()) {
				if (bullet.isActive()) {
					if (bullet.collides(obstacles[i])) {
						obstacles[i].destroy();
						bullet.deactivate();
						score = score + 1;
					}
				}
			}
//check if ship hits obstacle
			if (obstacles[i].isActive()) {
				if (spaceship.collides(obstacles[i])) {
					spaceship.loseLife();
				}
			}
//move obstacle back to top if it goes off screen
			if (obstacles[i].isOffScreen(height)) {
				double rewspawnXCord = 100 + i * 200;
				obstacles[i].respawn(rewspawnXCord);
			}
		}
//draws all the objects
		brush.setColor(Color.white);
		spaceship.paint(brush);
		brush.setColor(Color.yellow);
		bullet.paint(brush);
		brush.setColor(Color.red);
		for (int i = 0; i < obstacles.length; i++) {
			obstacles[i].paint(brush);
		}
//timer
		long currentTime = System.currentTimeMillis();
		long timePassed = currentTime - startTime;
		long secondsPassed = timePassed / 1000;
		int timeLeft = 30 - (int) secondsPassed;
		brush.setColor(Color.white);
		if (timeLeft <= 0) {
			// time up
			if (spaceship.getLives() > 0) {
				brush.drawString("Time's Up! Score: " + score, 330, 300);
				on = false;
			}
		}
//loss by collision
		else if (spaceship.getLives() <= 0) {
			brush.drawString("Game Over! Score: " + score, 300, 300);
			on = false;
		}
//update score and time
		else {
			brush.drawString("Score: " + score, 20, 40);
			brush.drawString("Time Left: " + timeLeft, 20, 60);
		}
	}

	/**
	 * runs when a key is pressed
	 * 
	 * @param e event happening
	 */
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_LEFT) {
			spaceship.setLeftPressed(true);
		}
		if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
			spaceship.setRightPressed(true);
		}
		if (e.getKeyCode() == KeyEvent.VK_UP) {
			spaceship.setUpPressed(true);
		}
		if (e.getKeyCode() == KeyEvent.VK_SPACE) {
			if (bullet.isActive() == false) {
				if (spaceship.getGun().canShoot() == true) {
					bullet.fireFrom(spaceship);
					spaceship.getGun().shoot();
				}
			}
		}
	}

	/**
	 * runs everytime a key is released
	 * 
	 * @param e event happening
	 */
	public void keyReleased(KeyEvent e) {
		// stops moving left when left key released
		if (e.getKeyCode() == KeyEvent.VK_LEFT) {
			spaceship.setLeftPressed(false);
		}
//stops moving right when left key released
		if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
			spaceship.setRightPressed(false);
		}
//stops moving up when left key released
		if (e.getKeyCode() == KeyEvent.VK_UP) {
			spaceship.setUpPressed(false);
		}
	}

	/**
	 * not needed but required
	 * 
	 * @param e event happening
	 */
	public void keyTyped(KeyEvent e) {
	}

	/**
	 * @param args for main
	 */
	public static void main(String[] args) {
		SuperSpaceShooter superspaceshooter = new SuperSpaceShooter();
		superspaceshooter.repaint();
	}
}
