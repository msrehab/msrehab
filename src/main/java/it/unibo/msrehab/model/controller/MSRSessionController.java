/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.MSRSession;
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
 * TODO: add documentation
 *
 * @author floriano
 *
 */
public class MSRSessionController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRSessionController.class);

    public MSRSessionController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public MSRSessionController(String persistenceUnit) {
        this.peristenceUnit = persistenceUnit;
    }

    private EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(this.peristenceUnit);
        }
        return emf.createEntityManager();
    }

    /**
     * Finds a session record in the DB, given the session id
     *
     * @param id the id of the record
     *
     * @return the record itself
     */
    public MSRSession getRecord(Integer id) {
        logger.info("Fetching session record...");
        EntityManager em = getEntityManager();
        MSRSession session = em.find(MSRSession.class, id);
        logger.info("...Finish fetching session record");
        em.close();
        return session;
    }

    /**
     * Adds a new session record to the database
     *
     * @param record the new record to be added to the database
     *
     * @return the session id if the session was successfully added, -1
     * otherwise
     */
    public int addRecord(MSRSession record) {
        logger.info("Start adding single session record...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding session record");
            return record.getId();
        } catch (PersistenceException ex) {
            logger.error("MSRSession persistence error: " + ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in MSRSessionController.addRecord() : " + ex1.getMessage());
            }
            try {
                em.getTransaction().begin();
                em.persist(record);
                em.getTransaction().commit();
                logger.info("...Finish adding session record");
                return record.getId();
            } catch (PersistenceException ex1) {
                logger.error("MSRSession persistence fatal error: " + ex1.getMessage());
                return -1;
            }
        } finally {
            em.close();
        }

    }

    /**
     * Updates a session record
     *
     * @param session the updated record
     *
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(MSRSession session) {
        logger.info("Start updating session record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            MSRSession data = em.find(session.getClass(), session.getId());
            if (session.getDifficulty() != null) {
                data.setDifficulty(session.getDifficulty());
            }
            if (session.getExercises() != null) {
                data.setExercises(session.getExercises());
            }
            if (session.getActive() != null) {
                data.setActive(session.getActive());
            }
            if (session.getUsrgrpid() != null) {
                data.setUsrgrpid(session.getUsrgrpid());
            }
            em.getTransaction().commit();
            logger.info("...Finish updating session record");
            return 1;
        } catch (PersistenceException ex) {
            logger.error("MSRSession persistence error: " + ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in MSRSessionController.updateRecord() : " + ex1.getMessage());
            }
            try {
                em.getTransaction().begin();
                MSRSession data = em.find(session.getClass(), session.getId());
                if (session.getDifficulty() != null) {
                    data.setDifficulty(session.getDifficulty());
                }
                if (session.getExercises() != null) {
                    data.setExercises(session.getExercises());
                }
                if (session.getActive() != null) {
                    data.setActive(session.getActive());
                }
                if (session.getUsrgrpid() != null) {
                    data.setUsrgrpid(session.getUsrgrpid());
                }
                em.getTransaction().commit();
                logger.info("...Finish updating session record");
                return 1;
            } catch (PersistenceException ex1) {
                logger.error("MSRSession persistence fatal error: " + ex1.getMessage());
                return -1;
            }
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a session record
     *
     * @param session the record to be deleted
     *
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(MSRSession session) {
        logger.info("Start deleting session record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            MSRSession data = em.find(session.getClass(), session.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting session record");
            return 1;
        } catch (PersistenceException ex) {
            logger.error("MSRSession persistence error: " + ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in MSRSessionController.deleteRecord() : " + ex1.getMessage());
            }
            try {
                em.getTransaction().begin();
                MSRSession data = em.find(session.getClass(), session.getId());
                em.remove(data);
                em.getTransaction().commit();
                logger.info("...Finish deleting session record");
                return 1;
            } catch (PersistenceException ex1) {
                logger.error("MSRSession persistence fatal error: " + ex1.getMessage());
                return -1;
            }
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAll() {
        logger.info("Fetching all sessions...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAll", MSRSession.class);
            sessionList = query.getResultList();
            return sessionList;

        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllByUserOrGroup(Integer usrgrpid) {
        logger.info("Fetching session records by usrgrp id...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllByUserOrGroup", MSRSession.class)
                            .setParameter("usrgrpid", usrgrpid);
            sessionList = query.getResultList();
            return sessionList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllActiveByUserOrGroup(Integer usrgrpid) {
        logger.info("Fetching session records by usrgrp id...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllActiveByUserOrGroup", MSRSession.class)
                            .setParameter("usrgrpid", usrgrpid);
            sessionList = query.getResultList();
            return sessionList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllHospitalByUserOrGroup(Integer usrgrpid) {
        logger.info("Fetching hospital session records by usrgrp id...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllHospitalByUserOrGroup", MSRSession.class)
                            .setParameter("usrgrpid", usrgrpid);
            sessionList = query.getResultList();
            return sessionList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllForGroups() {
        logger.info("Fetching all group sessions...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllForGroups", MSRSession.class);
            sessionList = query.getResultList();
            return sessionList;

        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllHospitalActiveForGroups() {
        logger.info("Fetching all hospital active group sessions...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllHospitalActiveForGroups", MSRSession.class);
            sessionList = query.getResultList();
            return sessionList;

        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllHomeActiveForGroups() {
        logger.info("Fetching all home active group sessions...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllHomeActiveForGroups", MSRSession.class);
            sessionList = query.getResultList();
            return sessionList;

        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllForPatients() {
        logger.info("Fetching all patient sessions...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllForPatients", MSRSession.class);
            sessionList = query.getResultList();
            return sessionList;

        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllForPatientsInGroup(Integer grpid) {
        logger.info("Fetching all sessions for patients in groups ...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllForPatientsInGroup", MSRSession.class)
                            .setParameter("grpid", grpid);
            sessionList = query.getResultList();
            return sessionList;

        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllHospitalActiveForPatients() {
        logger.info("Fetching all hospital active patient sessions...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllHospitalActiveForPatients", MSRSession.class);
            sessionList = query.getResultList();
            return sessionList;

        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRSession> findAllHomeActiveForPatients() {
        logger.info("Fetching all home active patient sessions...");
        List<MSRSession> sessionList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("MSRSession.findAllHomeActiveForPatients", MSRSession.class);
            sessionList = query.getResultList();
            return sessionList;

        } catch (NoResultException ex) {
            logger.error("... Error while fetching session from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

}
