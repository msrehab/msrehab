/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.ExElement;
import it.unibo.msrehab.model.ExElement.CategoryValue;
import java.util.ArrayList;
import java.util.Collections;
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

public class ExElementController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(ExElementController.class);

    public ExElementController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public ExElementController(String persistenceUnit) {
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
    public ExElement getRecord(Integer id) {
        logger.info("Fetching ex element record...");
        EntityManager em = getEntityManager();
        ExElement exElement = em.find(ExElement.class, id);
        logger.info("...Finish fetching ex element record");
        em.close();
        return exElement;
    }
    
    /**
     * Adds a new ex element record to the database 
     *
     * @param record the new record to be added to the database
     * 
     * @return the ex element id if the ex element was successfully add, -1 otherwise
     */
    public int addRecord(ExElement record) {
        logger.info("Start adding single ex element record...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding ex element user record");
            return record.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("ExElement persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

    /**
     * Updates a ex element record
     *
     * @param exElement the updated record
     * 
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(ExElement exElement) {
        logger.info("Start updating ex element record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            ExElement data = em.find(exElement.getClass(), exElement.getId());
            if (exElement.getCategory() != null) {
                data.setCategory(exElement.getCategory());
            }
            if (exElement.getElname() != null) {
                data.setElname(exElement.getElname());
            }
            if (exElement.getUrl() != null) {
                data.setUrl(exElement.getUrl());
            }
            em.getTransaction().commit();
            logger.info("...Finish updating ex element record");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while updating ex element record: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a ex element record
     * 
     * @param exElement the record to be deleted
     * 
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(ExElement exElement) {
        logger.info("Start deleting ex element record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            ExElement data = em.find(exElement.getClass(), exElement.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting ex element record");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while deteting ex element record: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    public List<ExElement> findAll() {
        logger.info("Fetching all ex elements...");
        List<ExElement> exElementList;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("ExElement.findAll", ExElement.class);
            exElementList = query.getResultList();
            return exElementList;
            
        } catch (NoResultException ex) {
            logger.error("... Error while fetching ex element from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<ExElement> getAllRecordsByCategory(CategoryValue cat) {
        logger.info("Fetching ex element record by category id...");
        List<ExElement> exElementList;
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("ExElement.findAllByCategory", ExElement.class)
                    .setParameter("categoryid", cat);
            exElementList = query.getResultList();
            return exElementList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching ex element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
        
    public List<ExElement> getRandomRecordsByCategory(CategoryValue cat, Integer n) {
        logger.info("Random fetching " + n + " ex element record by category id...");
        List<ExElement> allExElementList,
                resExElementList = new ArrayList<ExElement>();
        EntityManager em = getEntityManager();

        try {
            Query query = em.createNamedQuery("ExElement.findAllByCategory", ExElement.class).setParameter("categoryid", cat);
            allExElementList = query.getResultList();
          //  ArrayList<Integer> nonReplicare=new ArrayList();
        } catch (NoResultException ex) {
            logger.error("... Error while fetching ex element from db: " + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
        int index, size = allExElementList.size();
        for(int i=0; i<n; i++)
        {
            index = (int)(Math.random()*size);
            resExElementList.add(allExElementList.get(index));
        }
        return resExElementList;
    }
    
     public List<ExElement> getRandomRecordsByCategoryModifyS(CategoryValue cat, Integer n) {
        logger.info("Random fetching " + n + " ex element record by category id...");
        List<ExElement> allExElementList,
                resExElementList = new ArrayList<ExElement>();
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("ExElement.findAllByCategory", ExElement.class).setParameter("categoryid", cat);
            allExElementList = query.getResultList();
            int index, size = allExElementList.size(); 
            ExElement tmp;
            if(size>n)
            {
            for(int i=0; i<n; i++) {
                index = (int)(Math.random()*size);
                resExElementList.add(allExElementList.get(index));
            }
            }
            else 
            {
                 
                resExElementList.addAll(allExElementList);
               
                for(int i=size-1; i<n; i++) {
                index = (int)(Math.random()*size);
                resExElementList.add(allExElementList.get(index));
            }
                for(int i=0;i<n;i++){
                 do{
                index = (int)(Math.random()*n);
                 }while(index!=i);
                 tmp=resExElementList.remove(index);
                 resExElementList.add(i,tmp);
                 
                }
            
            
            }
            return resExElementList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching ex element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
  
    
    
    
    
    
    public List<ExElement> getUniqueRandomRecordsByCategory(CategoryValue cat, Integer n) {
        logger.info("Random fetching " + n + " ex element record by category id...");
        List<ExElement> allExElementList,
                resExElementList = new ArrayList<ExElement>();
        EntityManager em = getEntityManager();
        try
        {
            Query query = em.createNamedQuery("ExElement.findAllByCategory", ExElement.class).setParameter("categoryid", cat);
            allExElementList = query.getResultList();
            int index, size = allExElementList.size();
            for (int i = 0; i < n; i++) {
                ExElement e;
                do {
                    index = (int) (Math.random() * size);
                    e = allExElementList.get(index);
                } while (resExElementList.contains(e));
                resExElementList.add(e);
            }
            return resExElementList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching ex element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<ExElement> getUniqueRandomRecordsByCategoryAndDescription(CategoryValue cat, Integer n, String descr) {
        logger.info("Random fetching " + n + " ex element record by category id and description ...");
        List<ExElement> allExElementList,
                resExElementList = new ArrayList<>();
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("ExElement.findAllByCategoryAndDescription", ExElement.class).setParameter("categoryid", cat).setParameter("descr", descr);
            allExElementList = query.getResultList();
            int index, size = allExElementList.size();
            for (int i = 0; i < n; i++) {
                ExElement e;
                do {
                    index = (int) (Math.random() * size);
                    e = allExElementList.get(index);
                } while (resExElementList.contains(e));
                resExElementList.add(e);
            }
            return resExElementList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching ex element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<ExElement> getRandomRecordsForNbackByCategory(CategoryValue cat, Integer n, Integer nback) {
        logger.info("Random fetching " + n + " ex element record by category id...");
        List<ExElement> allExElementList,
                resExElementList = new ArrayList<ExElement>();
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("ExElement.findAllByCategory", ExElement.class).setParameter("categoryid", cat);
            allExElementList = query.getResultList();
            int index, size = allExElementList.size();
            for(int i=0; i<n; i++) {
                index = (int)(Math.random()*size);
                resExElementList.add(allExElementList.get(index));
            }
            for (int i = nback; i < n; i++) {
                if(Math.random() < 0.6) {//modificato la percentuale da 0,5 a 0,6 10/1/22
                    resExElementList.set(i-nback, resExElementList.get(i));
                }
            }
            return resExElementList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching ex element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<ExElement> getRandomRecordsByCategories(
            CategoryValue cat1,
            CategoryValue cat2,
            Integer n) {
        logger.info("Random fetching " + n + " ex element record by category ids...");
        List<ExElement> allExElementList,
                resExElementList = new ArrayList<ExElement>();
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("ExElement.findAllByCategory", ExElement.class).setParameter("categoryid", cat1);
            allExElementList = query.getResultList();
            int index, size = allExElementList.size();
            int n1 = n/2;
            for(int i=0; i<n1; i++) {
                index = (int)(Math.random()*size);
                resExElementList.add(allExElementList.get(index));
            }
            query = em.createNamedQuery("ExElement.findAllByCategory", ExElement.class).setParameter("categoryid", cat2);
            allExElementList = query.getResultList();
            size = allExElementList.size();
            int n2 = n - n1;
            for(int i=0; i<n2; i++) {
                index = (int)(Math.random()*size);
                resExElementList.add(allExElementList.get(index));
            }
            Collections.shuffle(resExElementList);
            return resExElementList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching ex element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
}
