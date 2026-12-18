/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.RaoTest;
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
public class RaoTestController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRUserController.class);

    public RaoTestController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public RaoTestController(String persistenceUnit) {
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
    public RaoTest getRecord(Integer id) {
        logger.info("Fetching Rao test record...");
        EntityManager em = getEntityManager();
        RaoTest raotest = em.find(RaoTest.class, id);
        logger.info("...Finish fetching Rao test record");
        em.close();
        return raotest;
    }

    /**
     * Adds a new Rao test to the database
     *
     * @param raoTest the new record to be added to the database
     *
     * @return the user id if the user was successfully add, -1 otherwise
     */
    public int addRecord(RaoTest raoTest) {
        logger.info("Start adding  patient profile...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(raoTest);
            em.getTransaction().commit();
            logger.info("...Finish adding patient profile");
            return raoTest.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("RaoTest persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

    /**
     * Updates a patient profile
     *
     * @param raotest the record to be updated
     *
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(RaoTest raotest) {
        logger.info("Start updating rao test...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            RaoTest data = em.find(raotest.getClass(), raotest.getId());
            
            data.setExaminator(raotest.getExaminator());
            data.setPasat2adj(raotest.getPasat2adj());
            data.setPasat2eq(raotest.getPasat2eq());
            data.setPasat2raw(raotest.getPasat2raw());
            data.setPasat3adj(raotest.getPasat3adj());
            data.setPasat3eq(raotest.getPasat3eq());
            data.setPasat3raw(raotest.getPasat3raw());
            data.setUserid(raotest.getUserid());
            data.setSdmtadj(raotest.getSdmtadj());
            data.setSdmteq(raotest.getSdmteq());
            data.setSdmtraw(raotest.getSdmtraw());
            data.setSpart1036adj(raotest.getSpart1036adj());
            data.setSpart1036eq(raotest.getSpart1036eq());
            data.setSpart1036raw(raotest.getSpart1036raw());
            data.setSpartdadj(raotest.getSpartdadj());
            data.setSpartdeq(raotest.getSpartdeq());
            data.setSpartdraw(raotest.getSpartdraw());
            data.setSrtcltradj(raotest.getSrtcltradj());
            data.setSrtcltreq(raotest.getSrtcltreq());
            data.setSrtcltrraw(raotest.getSrtcltrraw());
            data.setSrtltsadj(raotest.getSrtltsadj());
            data.setSrtltseq(raotest.getSrtltseq());
            data.setSrtltsraw(raotest.getSrtltsraw());
            data.setSrtdadj(raotest.getSrtdadj());
            data.setSrtdeq(raotest.getSrtdeq());
            data.setSrtdraw(raotest.getSrtdraw());
            data.setWlgadj(raotest.getWlgadj());
            data.setWlgeq(raotest.getWlgeq());
            data.setWlgraw(raotest.getWlgraw());

            em.getTransaction().commit();
            logger.info("...Finish updating Rao test");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while updating Rao test: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a Rao test
     *
     * @param raotest the Rao test to be deleted
     *
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(RaoTest raotest) {
        logger.info("Start deleting Rao test...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            RaoTest data = em.find(raotest.getClass(), raotest.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting Rao test");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while deteting Rao test: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    public List<RaoTest> findAllByUser(Integer id) {
        logger.info("Fetching Rao test record by patient id...");
        List<RaoTest> raoTestList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("RaoTest.findAllByUser", RaoTest.class)
                    .setParameter("userid", id);
            raoTestList = query.getResultList();
            return raoTestList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    

}
