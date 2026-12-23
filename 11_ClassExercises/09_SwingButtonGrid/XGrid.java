package C10;

import java.awt.GridLayout;
import javax.swing.*;

public class XGrid {

	JButton[][] buttons = new JButton[10][10];

	public void start() {
		JFrame frame = new JFrame("Grid of Xs");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new GridLayout(10, 10));

		for (int y = 0; y < 10; y++) {
			for (int x = 0; x < 10; x++) {
				final int xx = x;
				final int yy = y;

				JButton btn = new JButton("X");
				buttons[y][x] = btn;
				btn.addActionListener(e -> toggleArea(xx, yy));
				frame.getContentPane().add(btn);
			}
		}

		frame.pack();
		frame.setVisible(true);
	}

	public void toggleArea(int x, int y) {
		for (int row = y - 1; row < (y + 2); ++row) {
			for (int col = x - 1; col < (x + 2); ++col) {
				int r = (row < 0) ? 9 : row;
				int c = (col < 0) ? 9 : col;
				r = (row > 9) ? 0 : r;
				c = (col > 9) ? 0 : c;
				JButton btn = buttons[r][c];
				if (row == y && col == x) continue;
				if (btn.getText().equals("X")) {
					btn.setText("O");
				} else {
					btn.setText("X");
				}
			}
		}
	}

	public static void main(String[] args) {
		XGrid demo = new XGrid();
		demo.start();
	}

}
