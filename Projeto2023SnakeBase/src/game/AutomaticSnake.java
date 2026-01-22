package game;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import javax.swing.text.Position;

import environment.LocalBoard;
import gui.SnakeGui;
import environment.Cell;
import environment.Board;
import environment.BoardPosition;

public class AutomaticSnake extends Snake {
	private Random r = new Random();

	public AutomaticSnake(int id, LocalBoard board) {
		super(id, board);

	}

	@Override
    public void run() {
        doInitialPositioning();
        try {
            while (true) { // Check interruption status
                System.out.println(cells.getLast().getPosition().toString());
                List<BoardPosition> lista = getBoard().getNeighboringPositions(cells.getLast());
                Cell newPosition = new Cell(nextPos());
                System.out.println("snake " + super.getId() + " gonna move");

                super.move(newPosition);
                System.out.println("snake " + super.getId() + " | game is finished: " + super.getBoard().getIsFinished());

                if (!super.getBoard().getIsFinished()) {
                    System.out.println("snake gonna sleep , thread: " + super.getId());
                    try {
                        sleep(getBoard().PLAYER_PLAY_INTERVAL);
                    } catch (InterruptedException e) {
                        System.out.println("Thread interrupted while sleeping");

                        Thread.currentThread().interrupt();
                        return; 
                    }
                    System.out.println("snake woke up , thread: " + super.getId());
                } else {
                    System.out.println("cheguei " + super.getId());
                    return;
                }
            }
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            // Handle any other exceptions
        }
    }

	public BoardPosition nextPos() {
		BoardPosition next = null;
		// rever mais tarde
		for (BoardPosition bp : getBoard().getNeighboringPositions(cells.getLast())) {
			if (!getBoard().getCell(bp).isOcupiedBySnake()) {
				next = bp;
				break;
			}
		}
		for (BoardPosition bp : getBoard().getNeighboringPositions(cells.getLast())) {
			
			if (next.distanceTo(getBoard().getGoalPosition()) >= bp.distanceTo(getBoard().getGoalPosition()) && !getBoard().getCell(bp).isOcupiedBySnake() ) {
				next = bp;
			}
		}
		return next;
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
			
			if (next.distanceTo(getBoard().getGoalPosition()) >= bp.distanceTo(getBoard().getGoalPosition()) && !getBoard().getCell(bp).isOcupiedBySnake() && !bp.equals(point) ) {
				next = bp;
			}
		}
		return next;
	}

}
