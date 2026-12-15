package priject_6;


	import java.util.Set;
	import java.util.concurrent.ConcurrentHashMap;
	import java.util.concurrent.ExecutorService;
	import java.util.concurrent.Executors;
	import java.util.concurrent.TimeUnit;
	import java.util.concurrent.atomic.AtomicInteger;

	class ClientTask implements Runnable {
	    private final int clientId;
	    private final Set<Integer> activeClients;
	    private final AtomicInteger completedClients;
	    private final long processingTimeMs;

	    public ClientTask(int clientId, Set<Integer> activeClients,
	                      AtomicInteger completedClients, long processingTimeMs) {
	        this.clientId = clientId;
	        this.activeClients = activeClients;
	        this.completedClients = completedClients;
	        this.processingTimeMs = processingTimeMs;
	    }

	    @Override
	    public void run() {
	        String workerName = Thread.currentThread().getName();
	        activeClients.add(clientId);
	        System.out.println("[START] Client-" + clientId
	                + " | Worker: " + workerName
	                + " | Active Clients: " + activeClients);

	        try {
	            Thread.sleep(processingTimeMs);
	            int finishedCount = completedClients.incrementAndGet();
	            System.out.println("[DONE]  Client-" + clientId
	                    + " | Worker: " + workerName
	                    + " | Total Completed: " + finishedCount);
	        } catch (InterruptedException ex) {
	            Thread.currentThread().interrupt();
	            System.out.println("[INTERRUPTED] Client-" + clientId
	                    + " | Worker: " + workerName);
	        } finally {
	            activeClients.remove(clientId);
	            System.out.println("[EXIT]  Client-" + clientId
	                    + " | Worker: " + workerName
	                    + " | Active Clients Remaining: " + activeClients.size());
	        }
	    }
	}

	public class MultiClientTaskSimulator {

	    private static final int TOTAL_CLIENTS = 24;
	    private static final int POOL_SIZE = 4;

	    public static void main(String[] args) {
	        ExecutorService pool = Executors.newFixedThreadPool(POOL_SIZE);
	        Set<Integer> activeClients = ConcurrentHashMap.newKeySet();
	        AtomicInteger completedClients = new AtomicInteger(0);

	        System.out.println("Starting Multi-Client Task Simulator with "
	                + TOTAL_CLIENTS + " clients and pool size " + POOL_SIZE + "...");

	        for (int clientId = 1; clientId <= TOTAL_CLIENTS; clientId++) {
	            long workTimeMs = 150L + (clientId % 4) * 100L;
	            pool.submit(new ClientTask(clientId, activeClients, completedClients, workTimeMs));
	        }

	        // Orderly shutdown
	        pool.shutdown();
	        try {
	            if (!pool.awaitTermination(15, TimeUnit.SECONDS)) {
	                System.out.println("Timeout reached. Forcing shutdown...");
	                pool.shutdownNow();
	            }
	        } catch (InterruptedException ex) {
	            pool.shutdownNow();
	            Thread.currentThread().interrupt();
	        }

	        System.out.println("Shutdown complete. Final completed clients: "
	                + completedClients.get() + " / " + TOTAL_CLIENTS);
	    }
	}


