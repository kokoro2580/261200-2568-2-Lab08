import java.util.concurrent.CountDownLatch;

public class MultiTurtleThreads {

    private static void await(CountDownLatch go) {
        try { go.await(); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private static void nap() {
        try { Thread.sleep(1); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public static void main(String[] args) throws Exception {
        Turtle.bgcolor("midnightblue");

        Turtle bob = new Turtle();
        Turtle big = new Turtle();
        Turtle bew = new Turtle();

        CountDownLatch go = new CountDownLatch(1);

        // ตัวนี้ทำให้ thread “สลับคิว” ได้บ่อยขึ้น (ลดอาการเหมือนรอกัน)
        Turtle.Pacer pacer = MultiTurtleThreads::nap;

        Thread tbob = new Thread(() -> {
            await(go);
            Turtle.drawBob(bob, pacer);
            bob.speed(2);
            Turtle.bounceBob(bob, 999, pacer);
        }, "bob");

        Thread tbig = new Thread(() -> {
            await(go);
            Turtle.drawBig(big, pacer);
            big.speed(2);
            Turtle.bounceStd(big, 999, pacer);
        }, "big");

        Thread tbew = new Thread(() -> {
            await(go);
            Turtle.drawBew(bew, pacer);
            bew.speed(2);
            Turtle.bounceStd(bew, 999, pacer);
        }, "bew");

        tbob.start();
        tbig.start();
        tbew.start();

        go.countDown(); // ปล่อยให้เริ่มพร้อมกัน

        tbob.join();
        tbig.join();
        tbew.join();
    }
}
