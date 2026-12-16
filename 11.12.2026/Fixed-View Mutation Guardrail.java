import java.util.Arrays;
import java.util.List;
public class Fixed-View Mutation Guardrail {
    public static void main(String[] args) {
        String[] employees = {
            "MORNING",
            "EVENING",
            "NIGHT"
        };
        Arrays.fill(employees, "OPEN");
        System.out.println("After Filling: "
                + Arrays.toString(employees));t
        List<String> shifts = Arrays.asList(employees);
        System.out.println("List: " + shifts);
        shifts.set(0, "MORNING");
        System.out.println("After Modification: " + shifts);
        System.out.println("Original Array: "
                + Arrays.toString(employees));
        try {
            shifts.add("NIGHT");
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements to fixed-size List");
        }
    }
}
