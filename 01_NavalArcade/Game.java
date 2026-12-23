
public class Game {
	private Grid grid;
	private int userRow;
	private int userCol;
	private int shipRow1;
	private int shipCol1;
	private int shipRow2;
	private int shipCol2;
	private int yulei_upRow;
	private int yulei_upCol;
	private int yulei_downRow;
	private int yulei_downCol;
	private int msElapsed;
	
	private int timesGet;
	private int timeRemain;
	private int gameover;
	
	private int paodanRemain;
	private int yuleiRemain;

	public Game() {
		grid = new Grid(16, 30);
		userRow = 10;
		userCol = 2;
		shipRow1 = 10;
		shipCol1 = 1;
		shipRow2 = 10;
		shipCol2 = 0;
		
		msElapsed = 0;
		
		yuleiRemain = 20;
		paodanRemain = 10;
		
		timeRemain = 30;
		timesGet = 0;
		gameover = 0;
		
		yulei_upRow = -1;
		yulei_upCol = -1;
		yulei_downRow = -1;
		yulei_downCol = -1;

		updateTitle();
		grid.setImage(new Location(userRow, userCol), "xuefeng1.png");
		grid.setImage(new Location(shipRow1,shipCol1), "xuefeng2.png");
	}

	public void play() {
		while (!isGameOver() && !timeUp()) {
			grid.pause(10);
			handleKeyPress();
			if (msElapsed % 100 == 0) {
				scrollLeft();
			}
			if (msElapsed % 50 == 0) {
				yuleiup();
				yuleidown();
			}
			if (msElapsed % 10 == 0) {
				paodango();
			}
			if (msElapsed % 600 == 0) {
				populateRightEdge();
			}
			if (msElapsed % 600 == 0) {
				timeRemain--;
			}
			updateTitle();
			msElapsed += 10;
		}
		if (gameover == 1) {
			//lose
		}
		if (timeRemain == 0) {
			//timeup win
		}
	}

	public void handleKeyPress(){
		int key = grid.checkLastKeyPressed();
		System.out.println(key);
		if (key == 40){//down
			grid.setImage(new Location(userRow,userCol), null);
			grid.setImage(new Location(shipRow1,shipCol1), null);
			shipRow1++;
			userRow++;
			if (shipRow1 >= grid.getNumRows()) {
				userRow = grid.getNumRows() - 1;
				shipRow1 = grid.getNumRows() - 1;
			}
			grid.setImage(new Location(userRow,userCol), "xuefeng1.png");
			grid.setImage(new Location(shipRow1,shipCol1), "xuefeng2.png");
//			if (grid.getImage(new Location(shipRow1+1, shipCol1)) != null){
//				gameover = 1;
//			}
//			if (grid.getImage(new Location(userRow+1, userCol)) != null){
//				gameover = 1;
//			}
		}
		if (key == 38){//up
			grid.setImage(new Location(userRow,userCol), null);
			grid.setImage(new Location(shipRow1,shipCol1), null);
			shipRow1--;
			userRow--;
			if (userRow < 0) {
				userRow = 0;
				shipRow1 = 0;
			}
			grid.setImage(new Location(userRow,userCol), "xuefeng1.png");
			grid.setImage(new Location(shipRow1,shipCol1), "xuefeng2.png");
		}
		if (key == 37){//left
			grid.setImage(new Location(userRow,userCol), null);
			grid.setImage(new Location(shipRow1,shipCol1), null);
			userCol--;
			shipCol1--;
			if (userCol < 1) {
				userCol = 1;
				shipCol1 = 0;
			}
			grid.setImage(new Location(userRow,userCol), "xuefeng1.png");
			grid.setImage(new Location(shipRow1,shipCol1), "xuefeng2.png");
		}
		if (key == 39){//right
			grid.setImage(new Location(userRow,userCol), null);
			grid.setImage(new Location(shipRow1,shipCol1), null);
			userCol++;
			shipCol1++;
			if (userCol >= grid.getNumCols()) {
				userCol = grid.getNumCols() - 1;
				shipCol1 = grid.getNumCols() - 2;
			}
			grid.setImage(new Location(userRow,userCol), "xuefeng1.png");
			grid.setImage(new Location(shipRow1,shipCol1), "xuefeng2.png");
		}
		if (key == 87){//up yulei
			if (userRow > 0 && yuleiRemain > 0) {
				grid.setImage(new Location(userRow-1,userCol), "yulei_up.png");
				yuleiRemain--;
			}
		}
		if (key == 83){//down yulei
			if (userRow <= grid.getNumRows() - 2 && yuleiRemain > 0) {
				grid.setImage(new Location(userRow+1,userCol), "yulei_down.png");
				yuleiRemain--;
			}
		}
		if (key == 68){//paodan
			if (userCol < grid.getNumCols()-1 && paodanRemain > 0) {
				grid.setImage(new Location(userRow,userCol+1), "paodan.png");
				paodanRemain--;
			}
		}
	}
	public void populateRightEdge(){
		for (int row = 0; row < grid.getNumRows();row++) {
			if (Math.random() < .05) {
				grid.setImage(new Location(row,grid.getNumCols()-1), "zhanlie1.png");
			}
			if (Math.random() < .03) {
				grid.setImage(new Location(row,grid.getNumCols()-1), "xunyang1.png");
			}
			if (Math.random() < .05) {
				grid.setImage(new Location(row,grid.getNumCols()-1), "quzhu1.png");
			}
		}
	}
	public void scrollLeft(){
		for(int row = 0; row<grid.getNumRows();row++){
			for(int col = 0;col < grid.getNumCols()-1;col++){
				String s = grid.getImage(new Location(row, col+1));
				if (s == "xuefeng1.png" || s == "xuefeng2.png") {
					grid.setImage(new Location(row, col+1), s);
					if (col >= 1) {
						grid.setImage(new Location(row, col-1), null);
					}
				}
				else if (s == "zhanlie1.png"){
					if (grid.getImage(new Location(row, col)) == "xuefeng1.png"){
						gameover = 1;
					}
					if (col < grid.getNumCols()-2) {
						grid.setImage(new Location(row, col+2), "zhanlie2.png");
					}
					if (col < grid.getNumCols()-3) {
						grid.setImage(new Location(row, col+3), "zhanlie3.png");
					}
					if (col < grid.getNumCols()-4) {
						grid.setImage(new Location(row, col+4), "zhanlie4.png");
					}
					grid.setImage(new Location(row, col), s);
				}
				else if (s == "xunyang1.png"){
					if (grid.getImage(new Location(row, col)) == "xuefeng1.png"){
						gameover = 1;
					}
					if (col < grid.getNumCols()-2) {
						grid.setImage(new Location(row, col+2), "xunyang2.png");
					}
					if (col < grid.getNumCols()-3) {
						grid.setImage(new Location(row, col+3), "xunyang3.png");
					}
					grid.setImage(new Location(row, col), s);
				}
				else if (s == "quzhu1.png"){
					if (grid.getImage(new Location(row, col)) == "xuefeng1.png"){
						gameover = 1;
					}
					if (col < grid.getNumCols()-2) {
						grid.setImage(new Location(row, col+2), "quzhu2.png");
					}
					grid.setImage(new Location(row, col), s);
				}
				else {
					grid.setImage(new Location(row, col), s);
				}
			}
			grid.setImage(new Location(row, grid.getNumCols()-1), null);
		}
		grid.setImage(new Location(userRow, userCol), "xuefeng1.png");
		grid.setImage(new Location(shipRow1,shipCol1), "xuefeng2.png");
		if (yulei_upRow >= 0 && yulei_upCol < grid.getNumRows())
			grid.setImage(new Location(yulei_upRow, yulei_upCol), "yulei_up.png");
		if (yulei_downRow >= 0 && yulei_downCol < grid.getNumRows())
			grid.setImage(new Location(yulei_downRow, yulei_downCol), "yulei_down.png");
	}
	public void yuleiup() {
		for(int col = 0;col < grid.getNumCols()-1;col++){
			for(int row = 0; row<grid.getNumRows();row++){
				String s = grid.getImage(new Location(row, col));
				if (s == "yulei_up.png") {
					if (row-1 >=0) {
						String t = grid.getImage(new Location(row-1, col));
						if (t == "zhanlie1.png" || t == "xunyang1.png" || t == "quzhu1.png") {
							grid.setImage(new Location(row-1, col), null);
							grid.setImage(new Location(row-1, col+1), null);
							grid.setImage(new Location(row-1, col+2), null);
							grid.setImage(new Location(row-1, col+3), null);
							timesGet++;
							paodanRemain++;
							yuleiRemain++;
						}
						else if (t == "zhanlie2.png" || t == "xunyang2.png" || t == "quzhu2.png") {
							grid.setImage(new Location(row-1, col-1), null);
							grid.setImage(new Location(row-1, col), null);
							grid.setImage(new Location(row-1, col+1), null);
							grid.setImage(new Location(row-1, col+2), null);
							timesGet++;
							yuleiRemain++;
						}
						else if (t == "zhanlie3.png" || t == "xunyang3.png") {
							grid.setImage(new Location(row-1, col-2), null);
							grid.setImage(new Location(row-1, col-1), null);
							grid.setImage(new Location(row-1, col), null);
							grid.setImage(new Location(row-1, col+1), null);
							timesGet++;
							yuleiRemain++;
						}
						else if (t == "zhanlie4.png") {
							grid.setImage(new Location(row-1, col-3), null);
							grid.setImage(new Location(row-1, col-2), null);
							grid.setImage(new Location(row-1, col-1), null);
							grid.setImage(new Location(row-1, col), null);
							timesGet++;
							yuleiRemain++;
							timeRemain = timeRemain + 5;
						}
						else{
							grid.setImage(new Location(row-1, col), s);
						}
					}
					grid.setImage(new Location(row, col), null);
				}
			}
		}
	}
	public void yuleidown() {
		for(int col = grid.getNumCols()-1;col > 0 ;col--){
			for(int row = grid.getNumRows()-1; row > 0 ;row--){
				String s = grid.getImage(new Location(row, col));
				if (s == "yulei_down.png") {
					if (row+1 <= grid.getNumRows()-1) {
						String t = grid.getImage(new Location(row+1, col));
						if (t == "zhanlie1.png" || t == "xunyang1.png" || t == "quzhu1.png") {
							grid.setImage(new Location(row+1, col), null);
							grid.setImage(new Location(row+1, col+1), null);
							grid.setImage(new Location(row+1, col+2), null);
							grid.setImage(new Location(row+1, col+3), null);
							timesGet++;
							paodanRemain++;
							yuleiRemain++;
						}
						else if (t == "zhanlie2.png" || t == "xunyang2.png" || t == "quzhu2.png") {
							grid.setImage(new Location(row+1, col-1), null);
							grid.setImage(new Location(row+1, col), null);
							grid.setImage(new Location(row+1, col+1), null);
							grid.setImage(new Location(row+1, col+2), null);
							timesGet++;
							yuleiRemain++;
						}
						else if (t == "zhanlie3.png" || t == "xunyang3.png") {
							grid.setImage(new Location(row+1, col-2), null);
							grid.setImage(new Location(row+1, col-1), null);
							grid.setImage(new Location(row+1, col), null);
							grid.setImage(new Location(row+1, col+1), null);
							timesGet++;
							yuleiRemain++;
						}
						else if (t == "zhanlie4") {
							grid.setImage(new Location(row+1, col-3), null);
							grid.setImage(new Location(row+1, col-2), null);
							grid.setImage(new Location(row+1, col-1), null);
							grid.setImage(new Location(row+1, col), null);
							timesGet++;
							yuleiRemain++;
						}
						else{
							grid.setImage(new Location(row+1, col), s);
						}
					}
					grid.setImage(new Location(row, col), null);
				}
			}
		}
	}
	
	public void paodango() {
		for(int row = grid.getNumRows()-1;row > 0 ;row--){
			for(int col = grid.getNumCols()-1; col > 0 ;col--){
				String s = grid.getImage(new Location(row, col));
				if (s == "paodan.png") {
					if (col+1 <= grid.getNumCols()-1) {
						String t = grid.getImage(new Location(row, col+1));
						if (t == "zhanlie1.png" || t == "xunyang1.png" || t == "quzhu1.png") {
							grid.setImage(new Location(row, col+1), null);
							grid.setImage(new Location(row, col+2), null);
							grid.setImage(new Location(row, col+3), null);
							grid.setImage(new Location(row, col+4), null);
							timesGet++;
							yuleiRemain++;
							timeRemain = timeRemain + 5;
						}
						else {
							grid.setImage(new Location(row, col+1), s);
						}
					}
					grid.setImage(new Location(row, col), null);
				}
			}
		}
	}

	public int getScore() {
		return timesGet;
	}

	public void updateTitle() {
		grid.setTitle("Score: " + getScore() + " Time remain: " + timeRemain + " Torpedos Remain: " + yuleiRemain + " Shells Remain: " + paodanRemain);
	}

	public boolean isGameOver() {
		if (gameover == 1) {
			return true;
		}
		return false;
	}
	
	public boolean timeUp() {
		if (timeRemain == 0) {
			return true;
		}
		return false;
	}

	public static void test() {
		Game game = new Game();
		game.play();
	}
	public static void main(String[] args) {
		test();
	}
}