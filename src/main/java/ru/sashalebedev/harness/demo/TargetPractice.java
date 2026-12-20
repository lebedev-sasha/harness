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
    public static String packageOf(String sourcePath) {
        return sourcePath.substring("src/main/java/".length())
                .replace('/', '.')
                .replace('\\', '.');
    }

}
