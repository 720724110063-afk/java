
abstract class RobotModule {

    final int moduleId;

    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Module initialized");
        System.out.println("Module ID: " + moduleId);
    }

    abstract void performOperation();
}

class NavigationModule extends RobotModule {

    NavigationModule(int id) {
        super(id);
    }

    @Override
    void performOperation() {
        System.out.println("Robot is navigating to destination");
    }
}

class ObjectDetectionModule extends RobotModule {

    ObjectDetectionModule(int id) {
        super(id);
    }

    @Override
    void performOperation() {
        System.out.println("Robot is detecting objects");
    }
}

class ObstacleAvoidanceModule extends RobotModule {

    ObstacleAvoidanceModule(int id) {
        super(id);
    }

    @Override
    void performOperation() {
        System.out.println("Robot is avoiding obstacles");
    }
}

class Q10_AutonamousRobotControlSystem {
    public static void main(String[] args) {

        NavigationModule n = new NavigationModule(101);

        System.out.println("NAVIGATION MODULE");
        n.initialize();
        n.performOperation();

        System.out.println();

        ObjectDetectionModule o = new ObjectDetectionModule(102);

        System.out.println("OBJECT DETECTION MODULE");
        o.initialize();
        o.performOperation();

        System.out.println();

        ObstacleAvoidanceModule a =
            new ObstacleAvoidanceModule(103);

        System.out.println("OBSTACLE AVOIDANCE MODULE");
        a.initialize();
        a.performOperation();
    }
}
