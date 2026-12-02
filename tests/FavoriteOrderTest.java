package tv.nava.home;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Run with -ea and android.jar on the classpath.
public final class FavoriteOrderTest {
    public static void main(String[] args) {
        assert MainActivity.arrangeTarget(0, 1, 0, 7) == 1 : "right";
        assert MainActivity.arrangeTarget(1, -1, 0, 7) == 0 : "left";
        assert MainActivity.arrangeTarget(0, 0, 1, 7) == 4 : "down";
        assert MainActivity.arrangeTarget(4, 0, -1, 7) == 0 : "up";
        assert MainActivity.arrangeTarget(3, 0, 1, 7) == 6 : "short last row";
        assert MainActivity.arrangeTarget(3, 1, 0, 7) == 3 : "right must not wrap";
        assert MainActivity.arrangeTarget(4, -1, 0, 7) == 4 : "left must not wrap";
        assert MainActivity.arrangeTarget(6, 1, 0, 7) == 6 : "right edge of a partial row";
        assert MainActivity.arrangeTarget(6, 0, 1, 7) == 6 : "last row";
        assert MainActivity.arrangeTarget(0, 0, -1, 7) == 0 : "first row";
        assert MainActivity.arrangeTarget(8, 0, 1, 13) == 12 : "moves across grid pages";

        List<String> saved = new ArrayList<>(Arrays.asList("one", "missing", "two", "three", "offline"));
        MainActivity.replaceVisibleOrder(saved, Arrays.asList("two", "three", "one"));
        assert saved.equals(Arrays.asList("two", "missing", "three", "one", "offline")) : "unavailable apps changed slots";
    }
}
