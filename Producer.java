class Producer implements Runnable {
    private SharedBuffer buffer;

    public Producer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                buffer.produce(i);
                System.out.println("Produced: " + i);
                Thread.sleep(100); // Simulate time
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}