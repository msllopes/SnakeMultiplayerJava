package game;

import environment.BoardPosition;
import environment.LocalBoard;

public class ObstacleMover extends Thread {
    private Obstacle obstacle;
    private LocalBoard board;

    public ObstacleMover(Obstacle obstacle, LocalBoard board) {
        super();
        this.obstacle = obstacle;
        this.board = board;
    }

    @Override
    public void run(){
    	System.out.println("is running");
        try {
            while(obstacle.getRemainingMoves()!=0) {
            	if (board.getIsFinished())
            		this.interrupt();
            	// 3, 2,1
                this.sleep(obstacle.getInterval());;

                BoardPosition bp = null;
                for(int i = 0;i< board.NUM_COLUMNS;i++) {
                    for(int j = 0;j<board.NUM_ROWS;j++) {
                        if(obstacle.equals(board.getCell(new BoardPosition(i,j)).getGameElement())) {
                            bp = new BoardPosition(i,j);
                            break;
                    }
                }
                if ( bp !=null)
                    break;
                }
                System.out.println("updatessssssssssssssssssssssssssssssssssssssd, position"+bp.toString());
                obstacle.setRemainingMoves(obstacle.getRemainingMoves()-1);

                board.getCell(bp).removeObstacle();
                board.getCell(obstacle.nextPosiblePos()).setGameElement(obstacle);
                board.setChanged();
            }

        }catch (InterruptedException e) {
            e.printStackTrace();
            return;
        }


        // TODO
    }

} 
