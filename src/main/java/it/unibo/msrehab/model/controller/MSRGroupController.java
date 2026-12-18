/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.MSRGroup;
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
 * TODO: add documentation
 * 
 * @author floriano
 * 
 */

public class MSRGroupController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRGroupController.class);

    public MSRGroupController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public MSRGroupController(String persistenceUnit) {
        this.peristenceUnit = persistenceUnit;
    }

    private EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(this.peristenceUnit);
        }
        return emf.createEntityManager();
    }

    /**
     * Finds a group record in the DB, given the group id
     * 
     * @param id the id of the record
     * 
     * @return the record itself
     */
    public MSRGroup getRecord(Integer id) {
        logger.info("Fetching group record...");
        EntityManager em = getEntityManager();
        MSRGroup group = em.find(MSRGroup.class, id);
        logger.info("...Finish fetching group record");
        em.close();
        return group;
    }

    
    /**
     * Adds a new group record to the database
     *
     * @param record the new record to be added to the database
     * 
     * @return the group id if the group was successfully add, -1 otherwise
     */
    public int addRecord(MSRGroup record) {
        logger.info("Start adding single group record...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding single group record");
            return record.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("MSRGroup persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

    /**
     * Updates a group record
     *
     * @param group the updated record
     * 
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(MSRGroup group) {
        logger.info("Start updating group record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            MSRGroup data = em.find(group.getClass(), group.getId());
            if (group.getName() != null) {
                data.setName(group.getName());
            }
            if (group.getCid() != null) {
                data.setCid(group.getCid());
            }
            em.getTransaction().commit();
            logger.info("...Finish updating group record");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while updating group record: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a group record
     * 
     * @param group the record to be deleted
     * 
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(MSRGroup group) {
        logger.info("Start deleting group record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            MSRGroup data = em.find(group.getClass(), group.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting group record");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while deteting group record: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    public List<MSRGroup> findAllGroups() {
        logger.info("Fetching all groups...");
        List<MSRGroup> groupList;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("Group.findAll", MSRGroup.class);
            groupList = query.getResultList();
            return groupList;
            
        } catch (NoResultException ex) {
            logger.error("... Error while fetching group from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRGroup> findAllGroupsInCenter(Integer centerId) {
        logger.info("Fetching all groups in a center");
        List<MSRGroup> groupList;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("Group.findAllGroupsInCenter", MSRGroup.class)
                    .setParameter("cid", centerId);
            groupList = query.getResultList();
            return groupList;
            
        } catch (NoResultException ex) {
            logger.error("... Error while fetching group from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
}
