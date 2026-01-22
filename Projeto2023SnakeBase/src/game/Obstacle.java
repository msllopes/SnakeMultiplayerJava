package game;

import environment.Board;
import environment.BoardPosition;
import environment.LocalBoard;

public class Obstacle extends GameElement {
	
	
	private static final int NUM_MOVES=3;
	private static final int OBSTACLE_MOVE_INTERVAL = 400;
	private int remainingMoves=NUM_MOVES;
	private Board board;
	public Obstacle(Board board) {
		super();
		this.board = board;
	}
	
	public int getInterval() {
		return OBSTACLE_MOVE_INTERVAL;
	}
	
	public int getRemainingMoves() {
		return remainingMoves;
	}
	
	public Board getBoard() {
        return board;
    }

    public BoardPosition nextPosiblePos() {
        int x = (int) (Math.random() * Board.NUM_ROWS);
        int y = (int) (Math.random() * Board.NUM_COLUMNS);
        BoardPosition bp = new BoardPosition(x,y);
        if (!board.getCell(bp).isOcupied())
            return bp;
        else
            return nextPosiblePos();
    } 
    
    public void setRemainingMoves(int remainingMoves) {
		this.remainingMoves = remainingMoves;
	}
    


}
