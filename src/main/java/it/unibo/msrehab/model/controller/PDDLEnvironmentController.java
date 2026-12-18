/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.Environment;
import it.unibo.msrehab.model.Exercise;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author danger
 */
public class PDDLEnvironmentController {
    private static final Logger logger = LoggerFactory.getLogger(PDDLEnvironmentController.class);
    private String peristenceUnit = "DEFAULT_PU";
    private EntityManagerFactory emf;
    
    public PDDLEnvironmentController(){
        
    }
    private EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(this.peristenceUnit);
        }
        return emf.createEntityManager();
    }
    
     public Environment getRecord(Integer id) {
        logger.info("Fetching exercise record...");
        EntityManager em = getEntityManager();
        Environment ex = em.find(Environment.class, id);
        logger.info("...Finish fetching exercise record");
        em.close();
        return ex;
    }
     
    /* TODO implement this method */
     public int addRecord(Exercise record) {
        logger.info("Start adding single exercise record...");
        /*EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding exercise record");
            return record.getId();
        } catch (PersistenceException ex) {
            logger.error(ex.getMessage());
            return -1;
        } finally {
            em.close();
        }*/
        return -1;
    }
}
