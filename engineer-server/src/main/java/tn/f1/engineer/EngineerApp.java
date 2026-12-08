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
                    // Même ordre que les pilotes (id 1 à 22)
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
                        engineers.save(new Engineer("e" + id, names[i], id));
                        if (!laps[i].isEmpty())
                            strategies.save(new Strategy("s" + id, "e" + id, id, "Qatar 2026",
                                Arrays.stream(laps[i].split("-")).map(Integer::valueOf).toList()));
                    }
                };
            }
        }