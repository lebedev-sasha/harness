package ru.sashalebedev.harness.demo;

/**
 * Мишень для тестирования агентом. Агент правит её, а не боевой код.
 */
public final class TargetPractice {

    private TargetPractice() {
    }

    /**
     * Имя пакета по пути к файлу.
     *
     *<p>{@code "src/main/java/ru/sashalebedev/harness/agent/Agent.java"} -> {@code ru.sashalebedev.agent}
     *
     * @param sourcePath путь к файлу от корня проект, через прямые слэши.
     * @return имя пакета через точки.
     */
    public static SourceLocation packageOf(String sourcePath) {
        String fileName = sourcePath.substring(sourcePath.lastIndexOf('/') + 1);
        int lastDotIndex = fileName.lastIndexOf('.');
        String className;
        if (lastDotIndex > 0) {
            className = fileName.substring(0, lastDotIndex);
        } else {
            className = fileName;
        }
        return new SourceLocation(sourcePath.substring(0, sourcePath.lastIndexOf('/')), className);
    }
}
