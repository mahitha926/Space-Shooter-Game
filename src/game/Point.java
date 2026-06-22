package game;

/**
 * Just a super simple class to keep track of x and y coordinates for where
 * things are on the screen.
 * 
 * @author Vidhu Sampath and Mahitha
 */
/*
 * CLASS: Point DESCRIPTION: Ah, if only real-life classes were this
 * straight-forward. We'll use 'Point' throughout the program to store and
 * access coordinates.
 */
public class Point implements Cloneable {
	public double x, y;

	public Point(double inX, double inY) {
		x = inX;
		y = inY;
	}

//added sjp
	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}

	public void setX(double x) {
		this.x = x;
	}

	public void setY(double y) {
		this.y = y;
	}

	public Point clone() {
		return new Point(x, y);
	}
}
