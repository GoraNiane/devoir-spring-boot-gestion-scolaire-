package sn.edu.isep.dbe.p6.GestionScolaire.init;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import sn.edu.isep.dbe.p6.GestionScolaire.entity.Apprenant;
import sn.edu.repository.ApprenantRepository;

@Component
@Order(5)
public class initApprenant implements CommandLineRunner {

    @Autowired
    private ApprenantRepository apprenantRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Initializing Learners");

        if (apprenantRepository.count() == 0) {
            Apprenant a1 = new Apprenant();
            a1.setPrenom("Aicha");
            a1.setNom("Sadio");
            a1.setAdresse("Dakar");
            a1.setEmail("aicha.sadio@isep.sn");
            a1.setTelephone("771234567");
            apprenantRepository.save(a1);

            Apprenant a2 = new Apprenant();
            a2.setPrenom("Amy");
            a2.setNom("Ndiaye");
            a2.setAdresse("Thies");
            a2.setEmail("amy.ndiaye@isep.sn");
            a2.setTelephone("779876543");
            apprenantRepository.save(a2);

            System.out.println("2 learners initialized.");
        } else {
            System.out.println("Learners already present, initialization skipped.");
        }
    }
}
