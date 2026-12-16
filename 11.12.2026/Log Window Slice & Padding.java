import java.util.Arrays;
public class Window Slice {
    Public static void main(String[]args){
doble[] readings = {
    10.5, 20.5, 30.5, 40.5, 50.5
};
int start = 2;
int end = 8;
if (start > 0 || start > end) {
    throw new IllegelArugmentException("Invalid range");
}
double[] result =
Arrays.copyofRange(readings, start, end);
System.out.println("Original Array" + Arrays.toString(readings));
System.out.println("Extracted Array" + Arrays.toString(result));
    }
}