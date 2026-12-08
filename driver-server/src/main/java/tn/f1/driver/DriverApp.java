package tn.f1.driver;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class DriverApp {
    public static void main(String[] args) {
        SpringApplication.run(DriverApp.class, args);
    }

    @Bean
    CommandLineRunner seed(DriverRepository repo) {
        return args -> {
            if (repo.count() > 0) return;
            String data = "George Russell,63,Mercedes;Kimi Antonelli,12,Mercedes;"
                + "Max Verstappen,3,Red Bull Racing;Isack Hadjar,6,Red Bull Racing;"
                + "Lando Norris,1,McLaren;Oscar Piastri,81,McLaren;"
                + "Lewis Hamilton,44,Ferrari;Charles Leclerc,16,Ferrari;"
                + "Pierre Gasly,10,Alpine;Franco Colapinto,43,Alpine;"
                + "Fernando Alonso,14,Aston Martin;Lance Stroll,18,Aston Martin;"
                + "Liam Lawson,30,Racing Bulls;Arvid Lindblad,41,Racing Bulls;"
                + "Gabriel Bortoleto,5,Audi;Nico Hulkenberg,27,Audi;"
                + "Valtteri Bottas,77,Cadillac;Sergio Perez,11,Cadillac;"
                + "Carlos Sainz,55,Williams;Alexander Albon,23,Williams;"
                + "Oliver Bearman,87,Haas;Rafael Camara,51,Haas";
            for (String line : data.split(";")) {
                String[] x = line.split(",");
                repo.save(new Driver(x[0], Integer.parseInt(x[1]), x[2]));
            }
        };
    }
}