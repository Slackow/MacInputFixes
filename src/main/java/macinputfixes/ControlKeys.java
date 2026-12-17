package macinputfixes;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class ControlKeys {
    private static boolean installed;

    private ControlKeys() {}

    public static void install() {
        if (installed) return;
        try (InputStream input = ControlKeys.class.getResourceAsStream("/macinputfixes/libControlKeys.dylib")) {
            if (input == null) throw new IOException("Missing libControlKeys.dylib");
            Path file = Files.createTempFile("macinputfixes-", ".dylib");
            file.toFile().deleteOnExit();
            Files.copy(input, file, StandardCopyOption.REPLACE_EXISTING);
            System.load(file.toAbsolutePath().toString());
            installed = true;
        } catch (IOException | UnsatisfiedLinkError error) {
            System.err.println("[Mac Input Fixes] Keyboard shortcuts unavailable: " + error);
        }
    }
}
