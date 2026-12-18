/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.ChangeDifficulty;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author danger
 */
public class ChangeDifficultyController {
    
    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(ChangeDifficultyController.class);

    public ChangeDifficultyController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public ChangeDifficultyController(String persistenceUnit) {
        this.peristenceUnit = persistenceUnit;
    }

    private EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(this.peristenceUnit);
        }
        return emf.createEntityManager();
    }

    /**
     * Finds a ex element record in the DB, given the id
     * 
     * @param id the id of the record
     * 
     * @return the record itself
     */
    public ChangeDifficulty getRecord(Integer id) {
        logger.info("Fetching history record...");
        EntityManager em = getEntityManager();
        ChangeDifficulty cd = em.find(ChangeDifficulty.class, id);
        logger.info("...Finish fetching ChangeDifficulty record");
        em.close();
        return cd;
    }
    
    /**
     * Adds a new history record to the database 
     *
     * @param record the new record to be added to the database
     * 
     * @return the user id if the history record was successfully add, -1 otherwise
     */
    public int addRecord(ChangeDifficulty record) {
        logger.info("Start adding single ChangeDifficulty record...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding ChangeDifficulty record");
            return record.getId();
        } catch (PersistenceException ex) {
            logger.error("ChangeDifficulty persistence error: "+ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in ChangeDifficulty.addRecord() : "+ex1.getMessage());            
            }
            try {
                em.getTransaction().begin();
                em.persist(record);
                em.getTransaction().commit();
                logger.info("...Finish adding ChangeDifficulty record");
                return record.getId();
            } catch (PersistenceException ex1) {
                logger.error("ChangeDifficulty persistence fatal error: "+ex1.getMessage());            
                return -1;
            }
        } finally {
            em.close();
        }

    }
    
    public int updateRecord(ChangeDifficulty record) {
    logger.info("Start updating ChangeDifficulty record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            ChangeDifficulty data = em.find(record.getClass(), record.getId());
            if (record.getId()!= null) {
                data.setId(record.getId());
            }
            if (record.getHistoryid()!= null) {
                data.setHistoryid(record.getHistoryid());
            }
            if (record.getLevel()!= null) {
                data.setLevel(record.getLevel());
            }              
            em.getTransaction().commit();
            logger.info("...Finish updating ChangeDifficulty record");
            return 1;
        } catch (PersistenceException ex) {
            logger.error("ChangeDifficulty persistence error: "+ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in ChangeDifficulty.updateRecord() : "+ex1.getMessage());            
            }
            try {
                em.getTransaction().begin();
                ChangeDifficulty data = em.find(record.getClass(), record.getId());
                if (record.getId() != null) {
                    data.setId(record.getId());
                }
                if (record.getHistoryid() != null) {
                    data.setHistoryid(record.getHistoryid());
                }
                if (record.getLevel() != null) {
                    data.setLevel(record.getLevel());
                }
                em.getTransaction().commit();
                logger.info("...Finish updating ChangeDifficulty record");
                return 1;
            } catch (PersistenceException ex1) {
                logger.error("ChangeDifficulty persistence fatal error: "+ex1.getMessage());            
                return -1;
            }
        } finally {
            em.close();
        }
    }
    
    
    public List<ChangeDifficulty> findFromHistory(Integer historyid) {
        logger.info("Fetching history record by category id...");
        List<ChangeDifficulty> ha;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("ChangeDifficulty.findFromHistory", ChangeDifficulty.class)
                    .setParameter("historyid", historyid);
            
            ha = query.getResultList();
            return ha;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching history from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
}
