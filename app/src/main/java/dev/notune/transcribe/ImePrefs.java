package dev.notune.transcribe;

import android.content.Context;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

/**
 * Voice-keyboard layout preferences that carry a value rather than just being
 * present, stored as small files in filesDir like the other settings (the IME
 * runs in its own process, so it reads them straight off disk).
 */
public final class ImePrefs {
    private static final String ONE_HAND_FILE = "ime_one_hand";

    /** Sides the one-handed key column can take. Physical, not start/end. */
    public static final String SIDE_RIGHT = "right";
    public static final String SIDE_LEFT = "left";

    private ImePrefs() {}

    /**
     * Which side the one-handed key column sits on, or "" for the default
     * full-width rows. Anything else on disk reads as "": the settings screen
     * and the IME are separate processes reading the same file, so a value one
     * of them cannot make sense of must not leave them disagreeing about
     * whether the setting is on.
     */
    public static String getOneHandSide(Context ctx) {
        File f = new File(ctx.getFilesDir(), ONE_HAND_FILE);
        if (!f.exists()) return "";
        try {
            String side = new String(
                    Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8).trim();
            return SIDE_RIGHT.equals(side) || SIDE_LEFT.equals(side) ? side : "";
        } catch (IOException e) {
            return "";
        }
    }

    /** An empty side deletes the file, so absence stays the full-width default. */
    public static void setOneHandSide(Context ctx, String side) {
        File f = new File(ctx.getFilesDir(), ONE_HAND_FILE);
        if (side == null || side.isEmpty()) {
            f.delete();
            return;
        }
        try {
            Files.write(f.toPath(), side.getBytes(StandardCharsets.UTF_8));
        } catch (IOException ignored) { }
    }
}
