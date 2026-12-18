package interview;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Test13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ExecutorService executor=Executors.newFixedThreadPool(1);
		Future<String> result= executor.submit(()->{
			//Thread.sleep(10000);
			return "Hello";
		});
		
		try {
			System.out.println(result.get());
		} catch (InterruptedException | ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Main thread");
		executor.shutdown();
		
		// completable future
		//ExecutorService executor1=Executors.newFixedThreadPool(1);
		CompletableFuture<Void> cF=CompletableFuture.runAsync(()->{
			System.out.println("N");
		});
		cF.join();
		
		CompletableFuture<Integer> cf1=CompletableFuture.supplyAsync(()->{
			return 1;
		});
		CompletableFuture<Integer> cf2=CompletableFuture.supplyAsync(()->{
			return 2;
		});
		
		System.out.println(cf2.join());
		
		CompletableFuture<Integer> cf3= cf2.thenCombine(cf1, (x,y)->x+y);
		System.out.println(cf3.join());
		
		
	}

}

