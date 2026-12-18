/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.Exercise;
import java.util.ArrayList;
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

public class ExerciseController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(ExerciseController.class);

    public ExerciseController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public ExerciseController(String persistenceUnit) {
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
    public Exercise getRecord(Integer id) {
        logger.info("Fetching exercise record...");
        EntityManager em = getEntityManager();
        Exercise ex = em.find(Exercise.class, id);
        logger.info("...Finish fetching exercise record");
        em.close();
        return ex;
    }
    
    /**
     * Adds a new Integer record to the database 
     *
     * @param record the new record to be added to the database
     * 
     * @return the user id if the exercise record was successfully add, -1 otherwise
     */
    public int addRecord(Exercise record) {
        logger.info("Start adding single exercise record...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding exercise record");
            return record.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("Exercise persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

    /**
     * Updates a exercise record
     *
     * @param record the updated record
     * 
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(Exercise record) {
        logger.info("Start updating exercise record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Exercise data = em.find(record.getClass(), record.getId());
            if (record.getCategory() != null) {
                data.setCategory(record.getCategory());
            }
            if (record.getDescription() != null) {
                data.setDescription(record.getDescription());
            }
            if (record.getName() != null) {
                data.setName(record.getName());
            }
            
            em.getTransaction().commit();
            logger.info("...Finish updating exercise record");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while updating exercise record: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a  exercise record
     * 
     * @param record the record to be deleted
     * 
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(Exercise record) {
        logger.info("Start deleting exercise record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Exercise data = em.find(record.getClass(), record.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting exercise record");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while deleting exercise record: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    public List<Exercise> findAll() {
        logger.info("Fetching all exercise elements...");
        List<Exercise> hystoryList;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("Exercise.findAll", Exercise.class);
            hystoryList = query.getResultList();
            return hystoryList;
            
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<Exercise> findAllExercisesByCategory(
            Exercise.ExerciseCategoryValue category) {
        logger.info("Fetching exercise record by category id...");
        List<Exercise> exElementList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findAllByCategory", Exercise.class)
                    .setParameter("category", category);
            exElementList = query.getResultList();
            return exElementList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<Exercise> findAllExercisesByCategoryLike(
            String category) {
        logger.info("Fetching exercise record by category id...");
        List<Exercise> exElementList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findAllByCategoryLike", Exercise.class)
                    .setParameter("giorgio", category);
            exElementList = query.getResultList();
            return exElementList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public Integer findMinIdFromType(
            String type) {
        logger.info("Fetching exercise record by category id...");
       List<Object> element;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findMinIdFromType", Exercise.class)
                    .setParameter("type", type);
            element = query.getResultList();
            if((element.get(0))!=null)
                return (Integer) element.get(0);
            else
                return 0;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public Integer findMaxIdFromType(
            String type) {
        logger.info("Fetching exercise record by category id...");
       List<Object> element;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findMaxIdFromType", Exercise.class)
                    .setParameter("type", type);
            element = query.getResultList();
            if((element.get(0))!=null)
                return (Integer) element.get(0);
            else
                return 0;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public Integer findMinIdFromCategory(
            Exercise.ExerciseCategoryValue category) {
        logger.info("Fetching exercise record by category id...");
       List<Object> element;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findMinIdFromCategory", Exercise.class)
                    .setParameter("category", category);
            element = query.getResultList();
            return (Integer) element.get(0);
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public Integer findMaxIdFromCategory(
            Exercise.ExerciseCategoryValue category) {
        logger.info("Fetching exercise record by category id...");
       List<Object> element;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findMaxIdFromCategory", Exercise.class)
                    .setParameter("category", category);
            element = query.getResultList();
            return (Integer) element.get(0);
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<String> findAllType(){
        List<String> res=new ArrayList<String>();

        List<Object> element;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findAllType", Exercise.class);
            element = query.getResultList();
            for(Object item: element){
                res.add(""+item);
            }
            return res;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<Exercise> findAllCategory(String type){

        List<Exercise> elements;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findAllCategory", Exercise.class)
                    .setParameter("type", type);;
            elements = query.getResultList();
            return elements;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public String findFullName(Exercise.ExerciseCategoryValue category){

        List<Exercise> elements;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findFromCategory", Exercise.class)
                    .setParameter("category", category);;
            elements = query.getResultList();
            if(elements.size()>0)
                return elements.get(0).getFullName();
            else
                return "";
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public String findGlobalCategory(Exercise.ExerciseCategoryValue category){

        List<Exercise> elements;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findFromCategory", Exercise.class)
                    .setParameter("category", category);;
            elements = query.getResultList();
            if(elements.size()>0)
                return elements.get(0).getGlobalCategory();
            else
                return "";
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public String findTypeFromCategory(Exercise.ExerciseCategoryValue category){

        List<Exercise> elements;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Exercise.findFromCategory", Exercise.class)
                    .setParameter("category", category);;
            elements = query.getResultList();
            if(elements.size()>0)
                return elements.get(0).getType();
            else
                return "";
        } catch (NoResultException ex) {
            logger.error("... Error while fetching exercise from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    } 

}
