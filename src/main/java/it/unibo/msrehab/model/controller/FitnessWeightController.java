/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.FitnessWeight;
import it.unibo.msrehab.model.History;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.Query;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;


/**
 *
 * @author danger
 */
public class FitnessWeightController {
    private EntityManagerFactory emf;
    private final String peristenceUnit = "DEFAULT_PU";
    //private static final Logger logger = LoggerFactory.getLogger(FitnessWeightController.class);
    
    
    public enum DifficultyValue {
        easy, medium, difficult;
    };
    
    public FitnessWeightController(){
        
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
     * @param exId the id of the record
     * @param status
     * 
     * @return the record itself
     */
    public FitnessWeight getFitnessWeight(Integer exId) {
    //public FitnessWeight getFitnessWeight(Integer exId, Integer status) {
        //logger.info("Fetching exercise record by category id...");
        EntityManager em = getEntityManager();
        FitnessWeight record;
        try {
            //Query query
            //        = em.createNamedQuery("FitnessWeight.findAllByExercise", FitnessWeight.class)
            //        .setParameter("exid", exId).setParameter("status", status);
            Query query =
                    em.createNamedQuery("FitnessWeight.findAllByExercise", FitnessWeight.class)
                            .setParameter("exid", exId);
            record = (FitnessWeight) query.getSingleResult();
            return record;
        } catch (NoResultException ex) {
            //logger.error("... Error while fetching exercise from db: "
            //        + ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public Double calculateFitness(Boolean difficultyFlag, History h){
        
        double ft = 0;
        
        FitnessWeight w = getFitnessWeight(h.getExid());
        
        double pC = h.getpCorrect();
        double pM = h.getpMissed();
        double pW = h.getpWrong();
        double pT = h.getpTime();
        
        double beta = w.getBeta();
        double thr = w.getThr();
        boolean timeFlag = w.getTimeflag();
        double maxT = h.getMaxtime();
        String difficulty = h.getDifficulty();
        
        double precision = pC/(pC+pW);
        if(Double.isNaN(precision)) {
            precision=1;
        }
        double recall = pC/(pC+pM);
        if(Double.isNaN(recall)) {
            recall=1;
        }
        double t=(maxT-pT)/maxT;
        double t1=(1-thr)*t+thr;
        
        if(precision==0 && recall==0) {
            ft=0;
        }
        else {
            ft = (1+Math.pow(beta,2.0))*(precision*recall/(Math.pow(beta,2.0)*precision+recall));
        }
        
        if(timeFlag) {
            ft*=t1;
        }
                
        if (difficultyFlag) {
            double d = 0;// (DifficultyValue.valueOf(difficulty).ordinal()+1)*33;
            switch (difficulty) {
                case "easy":
                    d = 0.33;
                    break;
                case "medium":
                    d = 0.66;
                    break;
                case "difficult":
                    d = 1.0;
                    break;
                default:
                    d = 1.0;
                    break;
            }
            ft = ft*d;
        }
        
        return ft;
    }
        
}
