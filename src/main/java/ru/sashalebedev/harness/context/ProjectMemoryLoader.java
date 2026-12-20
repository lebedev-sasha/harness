package ru.sashalebedev.harness.context;

import jakarta.annotation.Nullable;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.stereotype.Component;
import ru.sashalebedev.harness.agent.AgentProperties;

@Component
public class ProjectMemoryLoader {

    static final String MEMORY_FILE = "HARNESS.md";

    static final int MAX_CHARS = 8000;

    private final Path workspaceRoot;

    public ProjectMemoryLoader(AgentProperties properties) {
        this.workspaceRoot = Path.of(properties.workspaceRoot()).toAbsolutePath().normalize();
    }

    public @Nullable String load() {
        Path file = workspaceRoot.resolve(MEMORY_FILE);
        if (!Files.isRegularFile(file)) {
            return null;
        }
        try {
            String content = Files.readString(file).strip();
            if (content.isEmpty()) {
                return null;
            }
            return content.length() <= MAX_CHARS
                ? content
                : content.substring(0, MAX_CHARS) + "\n... (обрезано)";
        } catch (IOException e) {
            return null;
        }
    }
}
