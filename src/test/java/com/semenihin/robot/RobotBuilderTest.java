package com.semenihin.robot;

import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static com.semenihin.robot.PartType.FEET;
import static com.semenihin.robot.PartType.HAND;
import static com.semenihin.robot.PartType.HEAD;
import static com.semenihin.robot.PartType.TORSO;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RobotBuilderTest {

    @Test
    void shouldCalculateRobotsCorrectly() {
        Map<PartType, Integer> parts = new EnumMap<>(PartType.class);
        parts.put(HEAD, 2);
        parts.put(TORSO, 2);
        parts.put(HAND, 4);
        parts.put(FEET, 4);

        RobotBuilder robotBuilder = new RobotBuilder();

        int robots = robotBuilder.maxRobotsCanBeBuilt(parts);

        assertEquals(2, robots);
    }

    @Test
    void shouldBuildOneRobotAndReduceInventoryCorrectly() {
        Map<PartType, Integer> inventory = new EnumMap<>(PartType.class);
        inventory.put(PartType.HEAD, 1);
        inventory.put(PartType.TORSO, 1);
        inventory.put(PartType.HAND, 2);
        inventory.put(PartType.FEET, 2);

        RobotBuilder builder = new RobotBuilder();

        int built = builder.buildRobot(inventory);

        assertEquals(1, built);
        assertEquals(0, inventory.get(PartType.HEAD));
        assertEquals(0, inventory.get(PartType.TORSO));
        assertEquals(0, inventory.get(PartType.HAND));
        assertEquals(0, inventory.get(PartType.FEET));
    }

    @Test
    void shouldBuildMultipleRobotsAndReduceInventoryCorrectly() {
        Map<PartType, Integer> inventory = new EnumMap<>(PartType.class);
        inventory.put(PartType.HEAD, 3);
        inventory.put(PartType.TORSO, 3);
        inventory.put(PartType.HAND, 10);
        inventory.put(PartType.FEET, 10);

        RobotBuilder builder = new RobotBuilder();

        int built = builder.buildRobot(inventory);

        assertEquals(3, built);
        assertEquals(0, inventory.get(PartType.HEAD));
        assertEquals(0, inventory.get(PartType.TORSO));
        assertEquals(4, inventory.get(PartType.HAND));
        assertEquals(4, inventory.get(PartType.FEET));
    }

    @Test
    void shouldReturnZeroAndNotModifyInventoryWhenNoRobotsCanBeBuilt() {
        Map<PartType, Integer> inventory = new EnumMap<>(PartType.class);
        inventory.put(PartType.HEAD, 1);
        inventory.put(PartType.TORSO, 0);
        inventory.put(PartType.HAND, 10);
        inventory.put(PartType.FEET, 10);

        Map<PartType, Integer> original = new EnumMap<>(inventory);

        RobotBuilder builder = new RobotBuilder();

        int built = builder.buildRobot(inventory);

        assertEquals(0, built);
        assertEquals(original, inventory);
    }

    @Test
    void shouldHandleEmptyInventory() {
        Map<PartType, Integer> inventory = new EnumMap<>(PartType.class);
        for (PartType type : PartType.values()) {
            inventory.put(type, 0);
        }

        RobotBuilder builder = new RobotBuilder();

        int built = builder.buildRobot(inventory);

        assertEquals(0, built);
        inventory.values().forEach(value -> assertEquals(0, value));
    }
}