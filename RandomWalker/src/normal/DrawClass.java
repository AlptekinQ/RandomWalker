package normal;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

public class DrawClass extends JPanel {
	public DrawClass() {
		//Code
		//Code
		//Code
		this.setPreferredSize(new Dimension(500, 500));
		this.setBackground(Color.GRAY);
	}

	public static void draw(int x1, int y1, int x2, int y2, Graphics g) {
		g.setColor(getRandomColor());
		g.drawLine(x1, y1, x2, y2);
	}

	@Override
	public void paintComponent(Graphics g) {
		System.out.println("Ich zeichne jetzt!");
		super.paintComponent(g);

		for (int i = 0; i < this.getWidth(); i++) {
			for (int j = 0; j < this.getHeight(); j++) {
				draw(i, j, i, j, g);
			}
		}
	}

	public static Color getRandomColor() {
		int randomNum = (int) (Math.random() * 6 + 1);
		
		System.out.println(randomNum);
		switch (randomNum) {
		case 1:
			return Color.BLUE;
		case 2:
			return Color.PINK;
		case 3:
			return Color.RED;
		case 4:
			return Color.BLACK;
		case 5:
			return Color.GREEN;
		case 6:
			return Color.ORANGE;
		}
		return null;
	}
}
