package ua.in.beroal.academy.prog.pro.contacts;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main.
 */
@SpringBootApplication
public class Main implements CommandLineRunner {

    private final DemoData demoData;

    public Main(DemoData demoData) {
        this.demoData = demoData;
    }

    @Override
    public void run(String... args) throws Exception {
        demoData.insert();
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}
