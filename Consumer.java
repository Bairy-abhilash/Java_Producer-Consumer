class Consumer implements Runnable {
    private SharedBuffer buffer;

    public Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                int value = buffer.consume();
                System.out.println("Consumed: " + value);
                Thread.sleep(150); // Simulate time
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}