package sn.edu.isep.dbe.p6.GestionScolaire.init;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import sn.edu.isep.dbe.p6.GestionScolaire.entity.Departement;
import sn.edu.repository.DepartementRepository;

@Component
@Order(2)
public class initDepartements implements CommandLineRunner {

    @Autowired
    private DepartementRepository departementRepository;

    @Override
    public void run(final String... args) throws Exception {
        System.out.println("Initializing Departments");

        if (departementRepository.count() == 0) {
            Departement d1 = new Departement();
            d1.setNom("Génie Logiciel");
            d1.setCode("GL");
            d1.setDescription("Département de Génie Logiciel");
            departementRepository.save(d1);

            Departement d2 = new Departement();
            d2.setNom("Réseaux et Télécommunications");
            d2.setCode("RT");
            d2.setDescription("Département Réseaux et Télécommunications");
            departementRepository.save(d2);

            Departement d3 = new Departement();
            d3.setNom("Génie Électronique");
            d3.setCode("GE");
            d3.setDescription("Département de Génie Électronique");
            departementRepository.save(d3);

            System.out.println("3 departments initialized.");
        } else {
            System.out.println("Departments already present, initialization skipped.");
        }
    }
}
