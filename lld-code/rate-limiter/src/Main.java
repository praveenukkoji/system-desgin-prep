import enums.Tier;
import model.User;
import service.RateLimitService;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    // call allowRequest func 20 times simultaneously
    static void checkConcurrency(RateLimitService rateLimiterService) throws InterruptedException {
        User freeUser1 = new User("free1", Tier.FREE);

        int threads = 20; // simulate 20 concurrent requests
        ExecutorService executor = Executors.newFixedThreadPool(threads);

        CyclicBarrier barrier = new CyclicBarrier(threads);
        CountDownLatch latch = new CountDownLatch(threads);

        for (int i = 1; i <= threads; i++) {
            final int reqNum = i;
            executor.submit(() -> {
                try {
                    // all threads wait here until barrier is full
                    barrier.await();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                boolean allowed = rateLimiterService.allowRequest(freeUser1);
                System.out.println(Thread.currentThread().getName() +
                        " | Request " + reqNum + " for FreeUser1: " + (allowed ? "ALLOWED" : "BLOCKED"));

                latch.countDown();
            });
        }

        latch.await(); // wait for all threads to finish
        executor.shutdown();
    }

    public static void main(String[] args) throws InterruptedException {
        RateLimitService rateLimiterService = new RateLimitService();

        // Test 1
//        User freeUser = new User("free", Tier.FREE); // 10 req in 60 sec
//        User premiumUser = new User("premium", Tier.PREMIUM); // 100 req in 60 sec
//
//        System.out.println("=== Free User Requests ===");
//        for (int i = 1; i <= 15; i++) {
//            boolean allowed = rateLimiterService.allowRequest(freeUser);
//            System.out.println("Request " + i + " for Free User: " + (allowed ? "ALLOWED" : "BLOCKED"));
//            Thread.sleep(100); // simulate delay between requests
//        }
//
//        System.out.println("\n=== Premium User Requests ===");
//        for (int i = 1; i <= 120; i++) {
//            boolean allowed = rateLimiterService.allowRequest(premiumUser);
//            System.out.println("Request " + i + " for Premium User: " + (allowed ? "ALLOWED" : "BLOCKED"));
//            Thread.sleep(100);
//        }


        // Test 2
        checkConcurrency(rateLimiterService);
    }
}