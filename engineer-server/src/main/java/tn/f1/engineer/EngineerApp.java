package tn.f1.engineer;

import java.util.Arrays;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class EngineerApp {
    public static void main(String[] args) {
        SpringApplication.run(EngineerApp.class, args);
    }

    @Bean
    CommandLineRunner seed(EngineerRepository engineers, StrategyRepository strategies) {
        return args -> {
            if (engineers.count() > 0) return;
            String[] teams = {"Mercedes", "Red Bull Racing", "McLaren", "Ferrari", "Alpine",
                "Aston Martin", "Racing Bulls", "Audi", "Cadillac", "Williams", "Haas"};
            String[] names = ("Marcus Dudley,Peter Bonnington,Gianpiero Lambiase,Richard Wood,"
                + "Will Joseph,Tom Stallard,Carlo Santi,Bryan Bozzi,"
                + "Josh Peckett,Stuart Barlow,Andrew Vizard,Gary Gannon,"
                + "Alexandre Iliopoulos,Pierre Hamelin,Jose Manuel Lopez,Steven Petrik,"
                + "John Howard,Carlo Pasetti,Gaetan Jego,James Urwin,"
                + "Ronan O'Hare,Laura Muller").split(",");
            String[] laps = ("11-34,11-35,11-31,11-31,11-38,11-33,16-37,15-30,14-41,27-46,18,8-24,"
                + "16-31,,9-30,10-37,9-30,21-45,11-31,16-33,13-31,10-37").split(",");
            for (int i = 0; i < names.length; i++) {
                long id = i + 1;
                engineers.save(new Engineer("e" + id, names[i], teams[i / 2], "Ingénieur de course", id));
                if (!laps[i].isEmpty())
                    strategies.save(new Strategy("s" + id, "e" + id, id, "Qatar 2026",
                        Arrays.stream(laps[i].split("-")).map(Integer::valueOf).toList()));
            }
            String[][] staff = {
                {"Hannah Schmitz", "Red Bull Racing", "Responsable stratégie de course"},
                {"Paul Monaghan", "Red Bull Racing", "Ingénieur en chef"},
                {"Pierre Waché", "Red Bull Racing", "Directeur technique"},
                {"Ravin Jain", "Ferrari", "Responsable stratégie de course"},
                {"Loïc Serra", "Ferrari", "Directeur technique (châssis)"},
                {"Carine Cridelich", "Haas", "Responsable stratégie de course"},
                {"James Allison", "Mercedes", "Directeur technique"},
                {"Mark Temple", "McLaren", "Directeur technique (performance)"},
                {"Dan Fallows", "Racing Bulls", "Directeur technique"},
                {"Andy Cowell", "Aston Martin", "Chief Strategy Officer"}};
            for (int i = 0; i < staff.length; i++)
                engineers.save(new Engineer("e" + (names.length + 1 + i),
                    staff[i][0], staff[i][1], staff[i][2], null));
        };
    }
}