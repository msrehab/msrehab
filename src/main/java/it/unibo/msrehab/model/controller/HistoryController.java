/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.Exercise;
import it.unibo.msrehab.model.History;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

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
public class HistoryController
{

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(HistoryController.class);

    public HistoryController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public HistoryController(String persistenceUnit) {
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
    public History getRecord(Integer id) {
        logger.info("Fetching history record...");
        EntityManager em = getEntityManager();
        History historyRecord = em.find(History.class, id);
        logger.info("...Finish fetching history record");
        em.close();
        return historyRecord;
    }

    /**
     * Adds a new history record to the database
     *
     * @param record the new record to be added to the database
     *
     * @return the user id if the history record was successfully add, -1
     * otherwise
     */
    public int addRecord(History record) {
        logger.info("Start adding single history record...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding history record");
            return record.getId();
        } catch (PersistenceException ex) {
            logger.error("History persistence error: " + ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in HistoryController.addRecord() : " + ex1.getMessage());
                java.util.logging.Logger.getLogger(HistoryController.class.getName()).log(Level.SEVERE, null, ex1);
            }
            try {
                em.getTransaction().begin();
                em.persist(record);
                em.getTransaction().commit();
                logger.info("...Finish adding history record");
                return record.getId();
            } catch (PersistenceException ex1) {
                logger.error("History persistence fatal error: " + ex1.getMessage());
                return -1;
            }
        } finally {
            em.close();
        }

    }

    /**
     * Updates a history record
     *
     * @param record the updated record
     *
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(History record) {
        logger.info("Start updating history record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            History data = em.find(record.getClass(), record.getId());
            if (record.getUserid() != null) {
                data.setUserid(record.getUserid());
            }
            if (record.getExid() != null) {
                data.setExid(record.getExid());
            }
            if (record.getSessid() != null) {
                data.setSessid(record.getSessid());
            }
            if (record.getPassed() != null) {
                data.setPassed(record.getPassed());
            }
            if (record.getAbsperformance() != null) {
                data.setAbsperformance(record.getAbsperformance());
            }
            if (record.getRelperformance() != null) {
                data.setRelperformance(record.getRelperformance());
            }
            if (record.getLevel() != null) {
                data.setLevel(record.getLevel());
            }
            if (record.getDifficulty() != null) {
                data.setDifficulty(record.getDifficulty());
            }
            data.setTimestamp(record.getTimestamp());
            em.getTransaction().commit();
            logger.info("...Finish updating history record");
            return 1;
        } catch (PersistenceException ex) {
            logger.error("History persistence error: " + ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in HistoryController.updateRecord() : " + ex1.getMessage());
            }
            try {
                em.getTransaction().begin();
                History data = em.find(record.getClass(), record.getId());
                if (record.getUserid() != null) {
                    data.setUserid(record.getUserid());
                }
                if (record.getExid() != null) {
                    data.setExid(record.getExid());
                }
                if (record.getSessid() != null) {
                    data.setSessid(record.getSessid());
                }
                if (record.getPassed() != null) {
                    data.setPassed(record.getPassed());
                }
                if (record.getAbsperformance() != null) {
                    data.setAbsperformance(record.getAbsperformance());
                }
                if (record.getRelperformance() != null) {
                    data.setRelperformance(record.getRelperformance());
                }
                if (record.getLevel() != null) {
                    data.setLevel(record.getLevel());
                }
                if (record.getDifficulty() != null) {
                    data.setDifficulty(record.getDifficulty());
                }
                data.setTimestamp(record.getTimestamp());
                em.getTransaction().commit();
                logger.info("...Finish updating history record");
                return 1;
            } catch (PersistenceException ex1) {
                logger.error("History persistence fatal error: " + ex1.getMessage());
                return -1;
            }
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a ex element record
     *
     * @param record the record to be deleted
     *
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(History record) {
        logger.info("Start deleting history record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            History data = em.find(record.getClass(), record.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting history record");
            return 1;
        } catch (PersistenceException ex) {
            logger.error("History persistence error: " + ex.getMessage());
            try {
                em.getTransaction().rollback();
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException ex1) {
                logger.error("InterruptedException in HistoryController.deleteRecord() : " + ex1.getMessage());
            }
            try {
                em.getTransaction().begin();
                History data = em.find(record.getClass(), record.getId());
                em.remove(data);
                em.getTransaction().commit();
                logger.info("...Finish deleting history record");
                return 1;
            } catch (PersistenceException ex1) {
                logger.error("History persistence fatal error: " + ex1.getMessage());
                return -1;
            }
        } finally {
            em.close();
        }
    }

    public List<History> findAll() {
        logger.info("Fetching all history elements...");
        List<History> hystoryList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAll", History.class);
            hystoryList = query.getResultList();
            return hystoryList;

        } catch (NoResultException ex) {
            logger.error("... Error while fetching history from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public int findMaxHistoryIdForUIDSIDEXID(Integer userid, Integer sessid, Integer exid)
    {
        logger.info("Fetching history record findMaxHistoryIdForUIDSIDEXID...");
       
        int ha;
        EntityManager em = getEntityManager();
        try {
            Query query= em.createNamedQuery("History.maxIdForUserIdSessIdExId",History.class)
                            .setParameter("userid", userid)
                            .setParameter("sessid", sessid)
                            .setParameter("exid", exid);
    ha = query.getMaxResults();
    return ha;
    } catch (NoResultException ex) {
            logger.error("... Error while fetching history from db: "
                    + ex.getMessage());
            return 0;
        } finally {
            em.close();
        }
    
    
    }
            
    public List<Object[]> findAllByExIdRange(Integer userid, Integer exIdInit, Integer exIdFinish, String difficulty, Integer group, Long start, Long end) {
        logger.info("Fetching history record by category id...");
        List<Object[]> ha;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByExIdRange", History.class)
                            .setParameter("userid", userid)
                            .setParameter("exIdInit", exIdInit)
                            .setParameter("exIdFinish", exIdFinish)
                            .setParameter("difficulty", difficulty)
                            .setParameter("group", group)
                            .setParameter("start", start)
                            .setParameter("end", end);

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

    public List<Object[]> findAllByType(Integer userid, String type, String difficulty, Integer group, Long start, Long end) {
        logger.info("Fetching history record by category id...");
        List<Object[]> ha;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByType", History.class)
                            .setParameter("userid", userid)
                            .setParameter("type", type)
                            .setParameter("difficulty", difficulty)
                            .setParameter("group", group)
                            .setParameter("start", start)
                            .setParameter("end", end);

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

    public List<Object[]> findAllByCategory(Integer userid, Exercise.ExerciseCategoryValue category, String difficulty, Integer group, Long start, Long end) {
        logger.info("Fetching history record by category id...");
        List<Object[]> ha;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByCategory", History.class)
                            .setParameter("userid", userid)
                            .setParameter("category", category)
                            .setParameter("difficulty", difficulty)
                            .setParameter("group", group)
                            .setParameter("start", start)
                            .setParameter("end", end);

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

    public List<Object[]> findAllByExIdRangeNoDifficulty(Integer userid, Integer exIdInit, Integer exIdFinish, Integer group, Long start, Long end) {
        logger.info("Fetching history record by category id...");
        List<Object[]> ha;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByExIdRangeNoDifficulty", History.class)
                            .setParameter("userid", userid)
                            .setParameter("exIdInit", exIdInit)
                            .setParameter("exIdFinish", exIdFinish)
                            .setParameter("group", group)
                            .setParameter("start", start)
                            .setParameter("end", end);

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

    public List<Object[]> findAllByTypeNoDifficulty(Integer userid, String type, Integer group, Long start, Long end) {
        logger.info("Fetching history record by category id...");
        List<Object[]> ha;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByTypeNoDifficulty", History.class)
                            .setParameter("userid", userid)
                            .setParameter("type", type)
                            .setParameter("group", group)
                            .setParameter("start", start)
                            .setParameter("end", end);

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

    public List<Object[]> findAllByCategoryNoDifficulty(Integer userid, Exercise.ExerciseCategoryValue category, Integer group, Long start, Long end) {
        logger.info("Fetching history record by category id...");
        List<Object[]> ha;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByCategoryNoDifficulty", History.class)
                            .setParameter("userid", userid)
                            .setParameter("category", category)
                            //.setParameter("difficulty",difficulty)
                            .setParameter("group", group)
                            .setParameter("start", start)
                            .setParameter("end", end);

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

    public List<Object[]> findAllByExIdSessIdRangeNoDifficulty(Integer userid, Integer sessid, Integer exIdInit, Integer exIdFinish, Integer group, Long start, Long end) {
        logger.info("Fetching history record by category id...");
        List<Object[]> ha;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByExIdSessIdRangeNoDifficulty", History.class)
                            .setParameter("userid", userid)
                            .setParameter("sessid", sessid)
                            .setParameter("exIdInit", exIdInit)
                            .setParameter("exIdFinish", exIdFinish)
                            .setParameter("group", group)
                            .setParameter("start", start)
                            .setParameter("end", end);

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

    public List<History> findAllByUserAndExercise(Integer userid, Integer exid) {
        logger.info("Fetching all history elements by user and exercise");
        List<History> historyList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByUserAndExercise", History.class)
                            .setParameter("userid", userid)
                            .setParameter("exid", exid);
            historyList = query.getResultList();
            return historyList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching history element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<History> findAllByUserAndExerciseAndSessid(Integer userid, Integer exid, Integer sessid) {
        logger.info("Fetching all history elements by user and exercise");
        List<History> historyList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByUserAndExerciseAndSessid", History.class)
                            .setParameter("userid", userid)
                            .setParameter("exid", exid)
                            .setParameter("sessid", sessid);
            historyList = query.getResultList();
            return historyList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching history element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<History> findAllByExerciseAndSessid(Integer exid, Integer sessid) {
        logger.info("Fetching all history elements by user and exercise");
        List<History> historyList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByExerciseAndSessid", History.class)
                            .setParameter("exid", exid)
                            .setParameter("sessid", sessid);
            historyList = query.getResultList();
            return historyList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching history element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<History> findAllByUser(Integer userid) {
        logger.info("Fetching all history elements by user and exercise");
        List<History> historyList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("History.findAllByUser", History.class)
                            .setParameter("userid", userid);
            historyList = query.getResultList();
            return historyList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching history element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    /**
     * Counts number of records of exercise exid in session sessid
     *
     * @param exid
     * @param sessid
     * @return true if there is at least one exercise, false otherwise
     */
    public boolean isExerciseInHistory(Integer exid, Integer sessid) {
        logger.info("Counting exercises of session in history");
        int countResult;
        EntityManager em = getEntityManager();
        try {
            countResult = ((Number) (em.createNamedQuery("History.countExerciseInSession")
                    .setParameter("exid", exid)
                    .setParameter("sessid", sessid)).getSingleResult()).intValue();
            return countResult > 0;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching history element from db: "
                    + ex.getMessage());
            return false;
        } finally {
            em.close();
        }
    }

    /**
     * Gets exercise with max timestamp
     *
     * @param interruptedExs
     * @param sessid
     * @param fromSessionId
     * @return exid of exercise with max timestamp
     */
    public Integer getLastInterruptedExercise(List<Integer> interruptedExs, Integer sessid, Integer fromSessionId) {
        logger.info("Getting last interrupted exercise");
        Integer lastInterruptedEx;
        List resultList;
        List hospitalSessResultList;
        EntityManager em = getEntityManager();
        try {
            resultList = em.createNamedQuery("History.findLastInterruptedExercise")
                    .setParameter("interruptedExs", interruptedExs)
                    .setParameter("sessid", sessid)
                    .getResultList();
            if (resultList.isEmpty()) {
                // L'ultimo esercizio interrotto non è stato interrotto in questa sessione, controllo nella sessione in ospedale           			 
                hospitalSessResultList = em.createNamedQuery("History.findLastInterruptedExercise")
                        .setParameter("interruptedExs", interruptedExs)
                        .setParameter("sessid", fromSessionId)
                        .getResultList();
                if (hospitalSessResultList.isEmpty()) {
                    lastInterruptedEx = 0;
                } else {
                    lastInterruptedEx = (Integer) hospitalSessResultList.get(0);
                }

            } else {
                lastInterruptedEx = (Integer) resultList.get(0);
            }
            return lastInterruptedEx;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching history element from db: "
                    + ex.getMessage());
            return 0;
        } finally {
            em.close();
        }
    }

}
