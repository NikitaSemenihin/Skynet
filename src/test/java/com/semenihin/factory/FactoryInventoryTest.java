package com.semenihin.factory;

import com.semenihin.robot.PartType;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class FactoryInventoryTest {
    @Test
    void onlyOneThreadCanTakeLastPart() throws InterruptedException {
        FactoryInventory inventory = new FactoryInventory();
        inventory.addPart(PartType.HEAD);

        AtomicInteger successCount = new AtomicInteger();

        Runnable task = () -> {
            if (inventory.takeParts(PartType.HEAD)) {
                successCount.incrementAndGet();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        assertEquals(1, successCount.get());
        assertEquals(0, inventory.getInventory().get(PartType.HEAD));
    }
}