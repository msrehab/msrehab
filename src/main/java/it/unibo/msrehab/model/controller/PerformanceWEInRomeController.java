/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.MSRUser;
import it.unibo.msrehab.model.PerformanceWEInRome;
import it.unibo.msrehab.util.SendMail;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.PersistenceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author sara
 */
public class PerformanceWEInRomeController {
    
    
    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRUserController.class);

    public PerformanceWEInRomeController() {
    }


    public PerformanceWEInRomeController(String persistenceUnit) {
        this.peristenceUnit = persistenceUnit;
    }

    private EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(this.peristenceUnit);
        }
        return emf.createEntityManager();
    }

        public int addRecord(PerformanceWEInRome record) {
        logger.info("Start adding single user record...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding single user record");
            return record.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("PerformaceWEInROmeController persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

}
