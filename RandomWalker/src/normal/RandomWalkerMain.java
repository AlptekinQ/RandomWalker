package normal;

import java.awt.Color;
import java.awt.Graphics;

public class RandomWalkerMain {

	private double x, y;

	public static void main(String[] args) {
		MyFrame frame = new MyFrame();
		DrawClass panel = new DrawClass();

		frame.setTitle("RandomWalker");
		frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
		frame.add(panel);
		frame.pack();
		frame.setVisible(true);

	}

	
}
