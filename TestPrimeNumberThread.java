class LazyPrimeFactorization implements Runnable {
    private boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void run() {
        try {
            int number = 2;
            while (true) {
                if (isPrime(number)) {
                    System.out.println("Lazy: " + number);
                }
                number++;
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class OptimizedPrimeFactorization implements Runnable {
    private boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i < Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void run() {
        try {
            int number = 2;
            while (true) {
                if (isPrime(number)) {
                    System.out.println("Optimized: " + number);
                }
                number++;
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class TestPrimeNumberThread {
    public static void main(String[] args) {
        LazyPrimeFactorization lazy = new LazyPrimeFactorization();
        OptimizedPrimeFactorization optimized = new OptimizedPrimeFactorization();

        Thread thread1 = new Thread(lazy);
        Thread thread2 = new Thread(optimized);

        thread1.start();
        thread2.start();
    }
}
