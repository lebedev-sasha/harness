package ru.sashalebedev.harness;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import ru.sashalebedev.harness.agent.Agent;

/**
 * Сценарий текущего урока. Единственный файл, который меняется «до» урока —
 * всё остальное мы дописываем по ходу.
 *
 * <p>Урок 1: хотим просто поговорить с агентом. Пока не с чем: класса Agent нет.
 */
@Component
@Profile("!test")
public class DemoRunner implements CommandLineRunner {

    private final Agent agent;

    public DemoRunner(Agent agent) {
        this.agent = agent;
    }

    @Override
    public void run(String... args) {
        //System.out.println(agent.run("В классе TargetPractice не реализован метод packageOf. Найди файл, прочитай его и реализуй этот метод."));
        //System.out.println(agent.run("Заведи в пакете ru.sashalebedev.harness.demo новый класс с именем SourceLocation, в котором два поля: packageName - имя пакета, className - имя класса без расширения. Затем поменяй сам метод packageOf так, чтобы он возвращал SourceLocation вместо строки. Второй метод не заводи, меняй существующий."));
        System.out.println(agent.run("""
                                     На какой ветке git мы сейчас работаем и есть ли незакоммиченные изменения?
                                     И что это вообще за проект? Ответь коротко."""));
    }
}
