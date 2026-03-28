package uz.pdp.forLesson.homework4_3;

import java.util.concurrent.atomic.AtomicInteger;

public class first {
    static void main() {
        var counter = new Counter();
        counter.counter();
    }
}
class Counter {

    private AtomicInteger sum = new AtomicInteger();

    public void counter() {
        sum.incrementAndGet();
    }
}
