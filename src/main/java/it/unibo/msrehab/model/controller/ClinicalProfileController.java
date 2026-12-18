/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.ClinicalProfile;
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
 * @author floriano
 */
public class ClinicalProfileController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRUserController.class);

    public ClinicalProfileController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public ClinicalProfileController(String persistenceUnit) {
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
    public ClinicalProfile getRecord(Integer id) {
        logger.info("Fetching profile record...");
        try {
            EntityManager em = getEntityManager();
            ClinicalProfile profile = em.find(ClinicalProfile.class, id);
            logger.info("...Finish fetching profile record");
            em.close();
            return profile;
        } catch (IllegalArgumentException e) {
            logger.error("...Error fetching profile record");
            return null;
        }
    }

    public List<ClinicalProfile> findAllByUser(Integer id) {
        logger.info("Fetching profile record by patient id...");
        List<ClinicalProfile> profileList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("ClinicalProfile.findAllByUser", ClinicalProfile.class)
                            .setParameter("userid", id);
            profileList = query.getResultList();
            return profileList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching profile from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    /**
     * Adds a new profile to the database
     *
     * @param profile the new record to be added to the database
     *
     * @return the user id if the user was successfully add, -1 otherwise
     */
    public int addRecord(ClinicalProfile profile) {
        logger.info("Start adding  patient profile...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(profile);
            em.getTransaction().commit();
            logger.info("...Finish adding patient profile");
            return profile.getId();
        } catch (PersistenceException ex) {
            logger.error("ClinicalProfile persistence error: " + ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in ClinicalProfileController.addRecord() : " + ex1.getMessage());
            }
            try {
                em.getTransaction().begin();
                em.persist(profile);
                em.getTransaction().commit();
                logger.info("...Finish adding patient profile");
                return profile.getId();
            } catch (PersistenceException ex1) {
                logger.error("ClinicalProfile persistence fatal error: " + ex1.getMessage());
                return -1;
            }
        } finally {
            em.close();
        }

    }

    /**
     * Updates a patient profile
     *
     * @param profile the record to be updated
     *
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(ClinicalProfile profile) {
        logger.info("Start updating patient profile...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            ClinicalProfile data = em.find(profile.getClass(), profile.getId());
            data.setDiagnosysyear(profile.getDiagnosysyear());
            data.setMstype(profile.getMstype());
            data.setDmt(profile.getDmt());
            data.setDmtdate(profile.getDmtdate());
            data.setSt(profile.getSt());
            data.setStdate(profile.getStdate());
            data.setMotsys(profile.getMotsys());
            data.setSensys(profile.getSensys());
            data.setVissys(profile.getVissys());
            data.setSphsys(profile.getSphsys());
            data.setCersys(profile.getCersys());
            data.setBrasys(profile.getBrasys());
            data.setEdssval(profile.getEdssval());
            data.setNotes(profile.getNotes());
            data.setTimestamp(profile.getTimestamp());
            em.getTransaction().commit();
            logger.info("...Finish updating patient profile");
            return 1;
        } catch (PersistenceException ex) {
            logger.error("ClinicalProfile persistence error: " + ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in ClinicalProfileController.deleteRecord() : " + ex1.getMessage());
            }
            try {
                em.getTransaction().begin();
                ClinicalProfile data = em.find(profile.getClass(), profile.getId());
                data.setDiagnosysyear(profile.getDiagnosysyear());
                data.setMstype(profile.getMstype());
                data.setDmt(profile.getDmt());
                data.setDmtdate(profile.getDmtdate());
                data.setSt(profile.getSt());
                data.setStdate(profile.getStdate());
                data.setMotsys(profile.getMotsys());
                data.setSensys(profile.getSensys());
                data.setVissys(profile.getVissys());
                data.setSphsys(profile.getSphsys());
                data.setCersys(profile.getCersys());
                data.setBrasys(profile.getBrasys());
                data.setEdssval(profile.getEdssval());
                data.setNotes(profile.getNotes());
                data.setTimestamp(profile.getTimestamp());
                em.getTransaction().commit();
                logger.info("...Finish updating patient profile");
                return 1;
            } catch (PersistenceException ex1) {
                logger.error("ClinicalProfile persistence fatal error: " + ex1.getMessage());
                return -1;
            }
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a patient profile
     *
     * @param profile the profile to be deleted
     *
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(ClinicalProfile profile) {
        logger.info("Start deleting patient profile...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            ClinicalProfile data = em.find(profile.getClass(), profile.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting patient profile");
            return 1;
        } catch (PersistenceException ex) {
            logger.error("ClinicalProfile persistence error: " + ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in ClinicalProfileController.deleteRecord() : " + ex1.getMessage());
            }
            try {
                em.getTransaction().begin();
                ClinicalProfile data = em.find(profile.getClass(), profile.getId());
                em.remove(data);
                em.getTransaction().commit();
                logger.info("...Finish deleting patient profile");
                return 1;
            } catch (PersistenceException ex1) {
                logger.error("ClinicalProfile persistence fatal error: " + ex1.getMessage());
                return -1;
            } finally {
                em.close();
            }
        }
    }
}
