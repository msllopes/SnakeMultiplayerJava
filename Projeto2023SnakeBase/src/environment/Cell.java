package environment;

import java.io.Serializable;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import javax.sound.midi.SysexMessage;

import game.GameElement;
import game.Goal;
import game.Obstacle;
import game.Snake;
import game.AutomaticSnake;

/**
 * Main class for game representation.
 * 
 * @author luismota
 *
 */
public class Cell {
	private BoardPosition position;
	private Snake ocuppyingSnake = null;
	private GameElement gameElement = null;
	private Lock lock = new ReentrantLock();
	private Condition tryToOccupy = lock.newCondition();
	private Condition tryToRelease = lock.newCondition();

	public GameElement getGameElement() {
		return gameElement;
	}

	public Cell(BoardPosition position) {
		super();
		this.position = position;
	}

	public BoardPosition getPosition() {
		return position;
	}

	public void request(Snake snake) throws InterruptedException {
		// TODO coordination and mutual exclusion
		System.out.println("request with "+ position.toString());
		System.out.println("is occupied: "+ isOcupied());
		lock.lock();
		//System.out.println(ocuppyingSnake);
		try {
			while (isOcupied()) {
	            tryToOccupy.await();
			}
			ocuppyingSnake = snake;
			tryToRelease.signalAll();
			
		} finally {
			lock.unlock();
		}
		//System.out.println("after"+ocuppyingSnake);
	}

	public void release() throws InterruptedException {
		// TODO
		System.out.println("oi");
		lock.lock();
		System.out.println("release "+ ocuppyingSnake);
		try {
			
			while (ocuppyingSnake == null) {
				tryToRelease.await();
			}
			ocuppyingSnake = null;
			tryToOccupy.signalAll();
		} finally {
			lock.unlock();
		}
		
	}


	public boolean isOcupiedBySnake() {
		return ocuppyingSnake != null;
	}

	public void setGameElement(GameElement element) {
		// TODO coordination and mutual exclusion
		gameElement = element;

	}

	public boolean isOcupied() {
		return isOcupiedBySnake() || (gameElement != null && gameElement instanceof Obstacle);
	}

	public Snake getOcuppyingSnake() {
		return ocuppyingSnake;
	}

	public Goal removeGoal() {
		setGameElement(null);
		return ((Goal) gameElement);
	}

	public void removeObstacle() {
		gameElement = null;
	}

	public Goal getGoal() {
		return (Goal) gameElement;
	}

	public boolean isOcupiedByGoal() {
		return (gameElement != null && gameElement instanceof Goal);
	}

}
