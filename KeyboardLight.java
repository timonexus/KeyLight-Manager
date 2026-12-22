
import java.io.IOException;
import java.nio.file.Path;

public class KeyboardLight {

    private static final String POWERSHELL =
            "C:\\Windows\\SysWOW64\\WindowsPowerShell\\v1.0\\powershell.exe";

    private static final Path SCRIPT =
            Path.of("light.ps1").toAbsolutePath();

    /** 0 = off, 1 = dim, 2 = bright */
    public static void setLevel(int level)
            throws IOException, InterruptedException {

        if (level < 0 || level > 2) {
            throw new IllegalArgumentException(
                    "Level must be 0, 1 or 2");
        }

        Process process = new ProcessBuilder(
                POWERSHELL,
                "-NoProfile",
                "-ExecutionPolicy", "Bypass",
                "-File", SCRIPT.toString(),
                String.valueOf(level)
        ).inheritIO().start();

        int exitCode = process.waitFor();

        if (exitCode != 0) {
            throw new IOException(
                    "PowerShell failed with exit code " + exitCode);
        }
    }

    public static void main(String[] args) throws Exception {
        for (int i = 0; i < 3; i++) {
            setLevel(2);
            Thread.sleep(500);

            setLevel(0);
            Thread.sleep(500);
        }
    }
}
