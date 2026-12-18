/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.NPSTest;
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
public class NPSTestController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRUserController.class);

    public NPSTestController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public NPSTestController(String persistenceUnit) {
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
    public NPSTest getRecord(Integer id) {
        logger.info("Fetching test record...");
        try {
            EntityManager em = getEntityManager();
            NPSTest test = em.find(NPSTest.class, id);
            logger.info("...Finish fetching test record");
            em.close();
            return test;
        } catch (IllegalArgumentException e) {
            logger.error("...Error fetching test record");
            return null;
        }
    }

    public List<NPSTest> findAllByUser(Integer id) {
        logger.info("Fetching test record by patient id...");
        List<NPSTest> testList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("NPSTest.findAllByUser", NPSTest.class)
                    .setParameter("userid", id);
            testList = query.getResultList();
            return testList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching test from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    /**
     * Adds a new profile to the database
     *
     * @param test the new record to be added to the database
     *
     * @return the user id if the user was successfully add, -1 otherwise
     */
    public int addRecord(NPSTest test) {
        logger.info("Start adding  patient test...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(test);
            em.getTransaction().commit();
            logger.info("...Finish adding patient test");
            return test.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("NPSTest persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

    /**
     * Updates a patient profile
     *
     * @param test the record to be updated
     *
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(NPSTest test) {
        logger.info("Start updating patient test...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            NPSTest data = em.find(test.getClass(), test.getId());

            data.setMfisc(test.getMfisc());
            data.setMfisp(test.getMfisp());
            data.setMfisps(test.getMfisps());
            data.setMfistot(test.getMfistot());
            data.setNotes(test.getNotes());
            data.setTmtaadj(test.getTmtaadj());
            data.setTmtaeq(test.getTmtaeq());
            data.setTmtaraw(test.getTmtaraw());
            data.setTmtbaadj(test.getTmtbaadj());
            data.setTmtbadj(test.getTmtbadj());
            data.setTmtbaeq(test.getTmtbaeq());
            data.setTmtbaraw(test.getTmtbaraw());
            data.setTmtbeq(test.getTmtbeq());
            data.setTmtbraw(test.getTmtbraw());
            data.setExaminator(test.getExaminator());
            data.setStai1(test.getStai1());
            data.setStai2(test.getStai2());
            data.setBeck(test.getBeck());
            data.setMsqol54(test.getMsqol54());
            data.setDkefsdescr(test.getDkefsdescr());
            data.setDkefscat(test.getDkefscat());
            em.getTransaction().commit();
            logger.info("...Finish updating patient test");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while updating patient test: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a patient test
     *
     * @param test the profile to be deleted
     *
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(NPSTest test) {
        logger.info("Start deleting patient test...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            NPSTest data = em.find(test.getClass(), test.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting patient test");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while deteting patient test: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }
}
