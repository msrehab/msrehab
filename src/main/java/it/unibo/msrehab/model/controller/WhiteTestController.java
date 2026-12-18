/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.WhiteTest;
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
public class WhiteTestController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRUserController.class);

    public WhiteTestController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public WhiteTestController(String persistenceUnit) {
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
    public WhiteTest getRecord(Integer id) {
        logger.info("Fetching white test record...");
        try {
            EntityManager em = getEntityManager();
            WhiteTest whiteTest = em.find(WhiteTest.class, id);
            logger.info("...Finish fetching white test record");
            em.close();
            return whiteTest;
        } catch (IllegalArgumentException e) {
            logger.error("...Error fetching white test record");
            return null;
        }
    }

    public List<WhiteTest> findAllByUser(Integer id) {
        logger.info("Fetching white test record by patient id...");
        List<WhiteTest> whiteTestList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("WhiteTest.findAllByUser", WhiteTest.class)
                    .setParameter("userid", id);
            whiteTestList = query.getResultList();
            return whiteTestList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching white test from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    /**
     * Adds a new white test to the database
     *
     * @param whiteTest the new record to be added to the database
     *
     * @return the user id if the user was successfully add, -1 otherwise
     */
    public int addRecord(WhiteTest whiteTest) {
        logger.info("Start adding  patient white test...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(whiteTest);
            em.getTransaction().commit();
            logger.info("...Finish adding patient white test");
            return whiteTest.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("WhiteTest persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

    /**
     * Updates a patient white test
     *
     * @param whiteTest the record to be updated
     *
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(WhiteTest whiteTest) {
        logger.info("Start updating patient white test...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            WhiteTest data = em.find(whiteTest.getClass(), whiteTest.getId());
            
            data.setAc01(whiteTest.getAc01());
            data.setAc02(whiteTest.getAc02());
            data.setAc03(whiteTest.getAc03());
            data.setAc04(whiteTest.getAc04());
            data.setAc05(whiteTest.getAc05());
            data.setAc06(whiteTest.getAc06());
            data.setAc07(whiteTest.getAc07());
            data.setAc08(whiteTest.getAc08());

            data.setAvs01(whiteTest.getAvs01());
            data.setAvs02(whiteTest.getAvs02());
            data.setAvs03(whiteTest.getAvs03());
            data.setAvs04(whiteTest.getAvs04());
            data.setAvs05(whiteTest.getAvs05());
            data.setAvs06(whiteTest.getAvs06());

            data.setL01(whiteTest.getL01());
            data.setL02(whiteTest.getL02());
            data.setL03(whiteTest.getL03());
            data.setL04(whiteTest.getL04());
            data.setL05(whiteTest.getL05());
            data.setL06(whiteTest.getL06());
            data.setL07(whiteTest.getL07());
            data.setL08(whiteTest.getL08());
            data.setL09(whiteTest.getL09());
            data.setL10(whiteTest.getL10());

            data.setMv01(whiteTest.getMv01());
            data.setMv02(whiteTest.getMv02());
            data.setMv03(whiteTest.getMv03());
            data.setMv04(whiteTest.getMv04());
            data.setMv05(whiteTest.getMv05());
            data.setMv06(whiteTest.getMv06());

            data.setMvs01(whiteTest.getMvs01());
            data.setMvs02(whiteTest.getMvs02());
            data.setMvs03(whiteTest.getMvs03());
            data.setMvs04(whiteTest.getMvs04());
            data.setMvs05(whiteTest.getMvs05());
            data.setMvs06(whiteTest.getMvs06());
            data.setMvs07(whiteTest.getMvs07());
            data.setMvs08(whiteTest.getMvs08());

            data.setExaminator(whiteTest.getExaminator());
            
           //data.setTimestamp(whiteTest.getTimestamp());

            em.getTransaction().commit();
            logger.info("...Finish updating patient white test");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while updating patient white test: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a patient white test
     *
     * @param whiteTest the white test to be deleted
     *
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(WhiteTest whiteTest) {
        logger.info("Start deleting patient white test...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            WhiteTest data = em.find(whiteTest.getClass(), whiteTest.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting patient white test");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while deteting patient white test: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

}
