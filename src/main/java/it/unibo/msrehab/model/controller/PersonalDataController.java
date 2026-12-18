/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.PersonalData;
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
public class PersonalDataController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRUserController.class);

    public PersonalDataController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public PersonalDataController(String persistenceUnit) {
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
    public PersonalData getRecord(Integer id) {
        logger.info("Fetching personal data record...");
        try {
            EntityManager em = getEntityManager();
            PersonalData data = em.find(PersonalData.class, id);
            logger.info("...Finish fetching personal data record");
            em.close();
            return data;
        } catch (IllegalArgumentException e) {
            logger.error("...Error fetching personal data record");
            return null;
        }
    }

    public List<PersonalData> findAllByUser(Integer id) {
        logger.info("Fetching personal data record by patient id...");
        List<PersonalData> personalDataList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("PersonalData.findAllByUser", PersonalData.class)
                    .setParameter("userid", id);
            personalDataList = query.getResultList();
            return personalDataList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching personal data from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    /**
     * Adds a new personal data to the database
     *
     * @param personalData the new record to be added to the database
     *
     * @return the user id if the user was successfully add, -1 otherwise
     */
    public int addRecord(PersonalData personalData) {
        logger.info("Start adding  patient personal data...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(personalData);
            em.getTransaction().commit();
            logger.info("...Finish adding patient personal data");
            return personalData.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("PersonalData persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

    /**
     * Updates a patient personal data
     *
     * @param personalData the record to be updated
     *
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(PersonalData personalData) {
        logger.info("Start updating patient personal data...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            PersonalData data = em.find(personalData.getClass(), personalData.getId());            
            data.setGender(personalData.getGender());
            data.setBirthyear(personalData.getBirthyear());
            data.setEducationyears(personalData.getEducationyears());
            data.setJob(personalData.getJob());
            data.setMaritalstatus(personalData.getMaritalstatus());
            data.setSonnumber(personalData.getSonnumber());
            data.setUserid(personalData.getUserid());
            data.setTimestamp(personalData.getTimestamp());
            em.getTransaction().commit();
            logger.info("...Finish updating patient personal data");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while updating patient personal data: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a patient personal data
     *
     * @param personalData the profile to be deleted
     *
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(PersonalData personalData) {
        logger.info("Start deleting patient personal data...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            PersonalData data = em.find(personalData.getClass(), personalData.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting patient personal data");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while deteting patient profile: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

}
