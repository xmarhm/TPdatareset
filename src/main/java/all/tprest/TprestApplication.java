package all.tprest;

import all.tprest.enums.Genre;
import all.tprest.model.Centre;
import all.tprest.model.Etudiant;
import all.tprest.repository.CentreRepository;
import all.tprest.repository.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TprestApplication {

    public static void main(String[] args) {
        SpringApplication.run(TprestApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CentreRepository centreRepo, EtudiantRepository etuRepo) {
        return args -> {
            Centre c1 = new Centre();
            c1.setNomCentre("Centre A");
            c1.setAdresse("Rabat");
            centreRepo.save(c1);

            Centre c2 = new Centre();
            c2.setNomCentre("Centre B");
            c2.setAdresse("Casablanca");
            centreRepo.save(c2);

            Etudiant e1 = new Etudiant();
            e1.setNom("Adnani");
            e1.setPrenom("Morad");
            e1.setGenre(Genre.Homme);
            e1.setCentre(c1);
            etuRepo.save(e1);

            Etudiant e2 = new Etudiant();
            e2.setNom("Sara");
            e2.setPrenom("Ben");
            e2.setGenre(Genre.Femme);
            e2.setCentre(c2);
            etuRepo.save(e2);
        };
    }

}
