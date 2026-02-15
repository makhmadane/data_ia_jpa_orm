package sn;


import sn.entity.Assurance;
import sn.repository.AssuranceRepository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        AssuranceRepository assuranceRepository = new AssuranceRepository();

        Assurance assurance = new Assurance("Dane LO",5000000);
        assuranceRepository.insert(assurance);





    }
}