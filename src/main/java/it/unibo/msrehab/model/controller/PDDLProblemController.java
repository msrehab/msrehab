/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.Problem;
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
 *
 * @author danger
 */
public class PDDLProblemController {
    
    private static final Logger logger = LoggerFactory.getLogger(PDDLProblemController.class);
    private String peristenceUnit = "DEFAULT_PU";
    private EntityManagerFactory emf;
    
    public PDDLProblemController(){
        
    }
    
    private EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(this.peristenceUnit);
        }
        return emf.createEntityManager();
    }
    
     public Problem getRecord(Integer id) {
        logger.info("Fetching exercise record...");
        EntityManager em = getEntityManager();
        Problem ex = em.find(Problem.class, id);
        logger.info("...Finish fetching exercise record");
        em.close();
        return ex;
    }
     
    public int addRecord(Problem record) {
        logger.info("Start adding single exercise record...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding exercise record");
            return record.getId();
        } catch (PersistenceException ex) {
            logger.error("Problem persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }
    
    public List<Problem> getRecordFromDifficulty(int difficulty){
        List<Problem> allExElementList,
                resExElementList = new ArrayList<Problem>();
        EntityManager em = getEntityManager();
        try {
            Query query
                    = em.createNamedQuery("Problem.findAllByDifficulty", Problem.class).setParameter("difficulty", difficulty);
            allExElementList = query.getResultList();
            return allExElementList;
        } catch (NoResultException ex) {
            logger.error("... Error while fetching ex element from db: "
                    + ex.getMessage());
            return null;
        } finally {
            em.close();
        }  
    }
}
