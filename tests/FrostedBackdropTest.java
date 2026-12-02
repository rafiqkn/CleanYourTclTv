package tv.nava.home;

import java.util.Arrays;

// Run with -ea and android.jar on the classpath; this check uses no Android runtime calls.
public final class FrostedBackdropTest {
    public static void main(String[] args) {
        int[] pixels = new int[9 * 7];
        int[] scratch = new int[pixels.length];
        Arrays.fill(pixels, 0xff3a6b9c);
        MainActivity.frostRows(pixels, scratch, 9, 7);
        MainActivity.frostRows(scratch, pixels, 7, 9);
        for (int pixel : pixels) assert pixel == 0xff3a6b9c : "flat color changed";

        Arrays.fill(pixels, 0xff000000);
        int center = 3 * 9 + 4;
        pixels[center] = 0xffff0000;
        MainActivity.frostRows(pixels, scratch, 9, 7);
        MainActivity.frostRows(scratch, pixels, 7, 9);
        assert pixels[center] == 0xff100000 : "weight or color channel changed";
        for (int offset : new int[]{-9, -1, 1, 9}) {
            assert pixels[center + offset] == 0xff0c0000 : "blur must spread in both directions";
        }
        assert pixels[center - 4] == 0xff000000 : "blur reached beyond the kernel";
        MainActivity.frostRows(new int[]{0xff000000, 0xffffffff}, scratch, 2, 1);
        assert scratch[0] == 0xff606060 && scratch[1] == 0xff9f9f9f : "edges must clamp";
    }
}
