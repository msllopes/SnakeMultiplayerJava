package game;

import java.io.Serializable;
import java.util.LinkedList;

import environment.LocalBoard;
import gui.SnakeGui;
import environment.Board;
import environment.BoardPosition;
import environment.Cell;

/**
 * Base class for representing Snakes. Will be extended by HumanSnake and
 * AutomaticSnake. Common methods will be defined here.
 * 
 * @author luismota
 *
 */
public abstract class Snake extends Thread implements Serializable {
	private static final int DELTA_SIZE = 10;
	protected LinkedList<Cell> cells = new LinkedList<Cell>();
	protected int size = 5;
	private int id;
	private Board board;
	private int sizeToGrow = 0;

	public Snake(int id, Board board) {
		this.id = id;
		this.board = board;
	}

	public int getSize() {
		return size;
	}

	public int getSizeToGrow() { // M
		return sizeToGrow;
	}

	public void setSizeToGrow(int sizeToGrow) {
		this.sizeToGrow = sizeToGrow;
	}

	public int getIdentification() {
		return id;
	}

	public int getLength() {
		return cells.size();
	}

	public LinkedList<Cell> getCells() {
		return cells;
	}

	protected BoardPosition getValidRandomPosition() {
		BoardPosition p = new BoardPosition((int) (Math.random() * board.NUM_ROWS),
				(int) (Math.random() * board.NUM_ROWS));
		if (board.getCell(p).isOcupied())
			getValidRandomPosition();
		return p;
	}

	protected void move(Cell cell) throws InterruptedException {
		Cell lastPosition = cells.getFirst();
		System.out.println("move snake to " + cell.getPosition());
		try {
			if (sizeToGrow != 0) { // MMMMMMMMMMMMMMMMM
				board.getCell(cell.getPosition()).request(this);
				sizeToGrow--;
			} else {
				if (board.getCell(cell.getPosition()).isOcupiedByGoal()) {
					setSizeToGrow(board.getCell(cell.getPosition()).getGoal().getValue());
				}
				board.getCell(cell.getPosition()).request(this);
				board.getCell(lastPosition.getPosition()).release();
				cells.removeFirst();
			}

			if (board.getCell(cell.getPosition()).getPosition().equals(board.getGoalPosition())) {
				Goal g = (Goal) board.getCell(cell.getPosition()).getGameElement();
				int value = g.captureGoal();
				if (value == -1) {
					// acabar jogo e registar no estado do jogo
				}

				board.getCell(board.getGoalPosition()).removeGoal();
				board.setGoalPosition(getValidRandomPosition());
				board.getCell(board.getGoalPosition()).setGameElement(g);
			}

			cells.add(board.getCell(cell.getPosition()));
			System.err.println("Snake " + getIdentification() + " starting at:" + getCells().getLast());
			board.setChanged();
		} catch (InterruptedException e1) {
				System.out.println("ocorreu exceção");
				moveToAlternativeCell(cell.getPosition());
				return;
		}

	}

	public BoardPosition nextPosAlternative(BoardPosition point) {
		BoardPosition next = null;
		// rever mais tarde
		for (BoardPosition bp : getBoard().getNeighboringPositions(cells.getLast())) {
			if (!getBoard().getCell(bp).isOcupiedBySnake() && !bp.equals(point)) {
				next = bp;
				break;
			}
		}
		for (BoardPosition bp : getBoard().getNeighboringPositions(cells.getLast())) {

			if (next.distanceTo(getBoard().getGoalPosition()) >= bp.distanceTo(getBoard().getGoalPosition())
					&& !getBoard().getCell(bp).isOcupiedBySnake() && !bp.equals(point)) {
				next = bp;
			}
		}
		return next;
	}

	public void moveToAlternativeCell(BoardPosition bpFailed) throws InterruptedException {
		BoardPosition validPoint = nextPosAlternative(bpFailed);
		System.out.println("valid point is:" + validPoint);
		move(board.getCell(validPoint));
	}

	public LinkedList<BoardPosition> getPath() {
		LinkedList<BoardPosition> coordinates = new LinkedList<BoardPosition>();
		for (Cell cell : cells) {
			coordinates.add(cell.getPosition());
		}

		return coordinates;
	}

	protected void doInitialPositioning() {
		// Random position on the first column.
		// At startup, snake occupies a single cell
		int posX = 0;
		int posY = (int) (Math.random() * Board.NUM_ROWS);
		BoardPosition at = new BoardPosition(posX, posY);
		while (board.getCell(at).isOcupied()) {
			posY = (int) (Math.random() * Board.NUM_ROWS);
			at = new BoardPosition(posX, posY);
		}
		try {
			board.getCell(at).request(this);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		cells.add(board.getCell(at));
		System.err.println("Snake " + getIdentification() + " starting at:" + getCells().getLast());
	}

	public Board getBoard() {
		return board;
	}

}
