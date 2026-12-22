abstract class RobotModule {

    private final int moduleId;

    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Module ID: " + moduleId);
        System.out.println("Module Initialized");
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Robot Navigation Started");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Object Detection Started");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Obstacle Avoidance Started");
    }
}

public class Abstract10 {

    public static void main(String[] args) {

        Navigation n1 = new Navigation(134);
        ObjectDetection o1 = new ObjectDetection(158);
        ObstacleAvoidance a1 = new ObstacleAvoidance(176);

        System.out.println("Navigation Module:");
        n1.initialize();
        n1.executeOperation();

        System.out.println("\nObject Detection Module:");
        o1.initialize();
        o1.executeOperation();

        System.out.println("\nObstacle Avoidance Module:");
        a1.initialize();
        a1.executeOperation();
    }
}
