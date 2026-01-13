package com.semenihin.robot;

import java.util.Map;

public class RobotBuilder {
    public int maxRobotsCanBeBuilt(Map<PartType, Integer> inventory) {
        return Math.min(
                Math.min(inventory.get(PartType.HEAD), inventory.get(PartType.TORSO)),
                Math.min(inventory.get(PartType.HAND) / 2, inventory.get(PartType.FEET) / 2)
        );
    }

    public int buildRobot(Map<PartType, Integer> inventory){
        int robotsCanBeBuilt = maxRobotsCanBeBuilt(inventory);

        if (robotsCanBeBuilt == 0) {
            return 0;
        } else {
            inventory.put(PartType.HEAD, inventory.get(PartType.HEAD) - robotsCanBeBuilt);
            inventory.put(PartType.TORSO, inventory.get(PartType.TORSO) - robotsCanBeBuilt);
            inventory.put(PartType.HAND, inventory.get(PartType.HAND) - robotsCanBeBuilt * 2);
            inventory.put(PartType.FEET, inventory.get(PartType.FEET) - robotsCanBeBuilt * 2);
            return robotsCanBeBuilt;
        }
    }
}
