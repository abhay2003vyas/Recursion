import java.util.*;
import java.lang.Math;

public class FruitBowl {
    public static double findDistance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }
    public static int crossProduct(int[] a, int[] b, int[] c) {
        return (b[0] - a[0]) * (c[1] - a[1]) - (b[1] - a[1]) * (c[0] - a[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] points = new int[n][2];
        for (int i = 0; i < n; i++) {
            points[i][0] = sc.nextInt();
            points[i][1] = sc.nextInt();
        }
        Arrays.sort(points, (a, b) -> (a[0] == b[0]) ? a[1] - b[1] : a[0] - b[0]);
        ArrayList<int[]> lowerHull = new ArrayList<>();
        for (int[] point : points) {
            while (lowerHull.size() >= 2 && crossProduct(lowerHull.get(lowerHull.size() - 2), lowerHull.get(lowerHull.size() - 1), point) <= 0) {
                lowerHull.remove(lowerHull.size() - 1); l
            }
            lowerHull.add(point);
        }
        double perimeter = 0.0;
        for (int i = 0; i < lowerHull.size() - 1; i++) {
            int[] p1 = lowerHull.get(i);
            int[] p2 = lowerHull.get(i + 1);
            perimeter += findDistance(p1[0], p1[1], p2[0], p2[1]);
        }
        System.out.println((int) Math.round(perimeter));
    }
}

