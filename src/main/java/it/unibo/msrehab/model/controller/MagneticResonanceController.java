/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.MagneticResonance;
import java.util.List;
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
 * @author floriano
 */
public class MagneticResonanceController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRUserController.class);

    public MagneticResonanceController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public MagneticResonanceController(String persistenceUnit) {
        this.peristenceUnit = persistenceUnit;
    }

    private EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(this.peristenceUnit);
        }
        return emf.createEntityManager();
    }

    /**
     * @param id the id of the record
     *
     * @return the record itself
     */
    public MagneticResonance getRecord(Integer id) {
        logger.info("Fetching resonance record...");
        try {
            EntityManager em = getEntityManager();
            MagneticResonance resonance = em.find(MagneticResonance.class, id);
            logger.info("...Finish fetching resonance record");
            em.close();
            return resonance;
        } catch (IllegalArgumentException e) {
            logger.error("...Error fetching NP profile record");
            return null;
        }
    }

    public List<MagneticResonance> findAllByClinicalprofileid(Integer id) {
        logger.info("Fetching resonance record by patient id...");
        List<MagneticResonance> resonanceList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MagneticResonance.findAllByClinicalprofileid", MagneticResonance.class)
                    .setParameter("clinicalprofileid", id);
            resonanceList = query.getResultList();
            return resonanceList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching resonance from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    /**
     * Adds a new resonance to the database
     *
     * @param resonance the new record to be added to the database
     *
     * @return the user id if the user was successfully add, -1 otherwise
     */
    public int addRecord(MagneticResonance resonance) {
        logger.info("Start adding patient resonance...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(resonance);
            em.getTransaction().commit();
            logger.info("...Finish adding patient resonance");
            return resonance.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("MagneticResonance persistence error: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

    /**
     * Updates a patient resonance
     *
     * @param resonance the record to be updated
     *
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(MagneticResonance resonance) {
        logger.info("Start updating patient resonance...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            MagneticResonance data = em.find(resonance.getClass(), resonance.getId());
            
            // copy from resonance to data
            data.setClinicalprofileid(resonance.getClinicalprofileid());
            data.setReport(resonance.getReport());
            data.setTimestamp(resonance.getTimestamp());

            em.getTransaction().commit();
            logger.info("...Finish updating patient resonance");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while updating patient resonance: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a patient resonance
     *
     * @param resonance the resonance to be deleted
     *
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(MagneticResonance resonance) {
        logger.info("Start deleting patient resonance...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            MagneticResonance data = em.find(resonance.getClass(), resonance.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting patient resonance");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while deteting patient resonance: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

}
