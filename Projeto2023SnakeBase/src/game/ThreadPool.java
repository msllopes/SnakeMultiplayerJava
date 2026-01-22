package game;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import environment.Board;
import environment.LocalBoard;

public class ThreadPool {
	public int maxThreads;
	private LocalBoard localBoard;
	private ArrayList<Runnable> lista;
	public ThreadPool(int max,LocalBoard board) {
		maxThreads= max;
		localBoard= board;
		lista  = new ArrayList<Runnable>();
	}
	
	public void init() {
		//criar threads para todos os Obstaculos
		ExecutorService pool = Executors.newFixedThreadPool(maxThreads);
		for (int i =0;i<localBoard.getObstacles().size(); i++) {
			Runnable t = new ObstacleMover(localBoard.getObstacles().get(i), localBoard );
			lista.add(t);
		}
		run(pool);
	}
		
	public void run(ExecutorService pool) {
		try {
			for (int i =0;i<localBoard.getObstacles().size();i++) {
				Runnable t = lista.get(i);
				pool.execute(t);
			}
		} catch (Exception e) {
			 pool.shutdownNow();     
		}
        pool.shutdown();     
	}
	
	
}
