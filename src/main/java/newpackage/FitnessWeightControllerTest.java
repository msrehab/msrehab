/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package newpackage;

import it.unibo.msrehab.model.History;
import it.unibo.msrehab.model.controller.FitnessWeightController;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author danger
 */
public class FitnessWeightControllerTest {
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }
    
    @Test
    public void testFitnessValueMonotoneGrown() {
        System.out.println("fitness value testing");
        FitnessWeightController ftw = new FitnessWeightController();
        
        boolean maggiore = true;
        double ft_old = 0;
        
        Double pTime = 10.0;
        int pCorrect = 0;
        int pMissed = 1;
        int pWrong = 0;
        String difficulty = "easy";
        History h=new History();
        h.setExid(1);
        h.setPassed(true);
        h.setUserid(0);
        h.setMaxtime((double)60);
               
        h.setpTime(pTime);
        h.setpMissed(pMissed);
        h.setpWrong(pWrong);        
        h.setDifficulty(difficulty);
        
        for(int i=1;i<=10;i++){   
            h.setpCorrect(i);
            h.setpWrong(10-i);    

            Double ft = ftw.calculateFitness(true, h);
            System.out.println("fitness: "+ft);

            maggiore = ft>=ft_old;
            ft_old=ft;
            assertEquals(true,maggiore);
        }
        ft_old = 0;
        h.setDifficulty("medium");
        for(int i=0;i<10;i++){ 
            h.setpCorrect(i);
            h.setpWrong(10-i);  


            Double ft = ftw.calculateFitness(true, h);
            System.out.println("fitness: "+ft);

            if(ft>=ft_old){
                maggiore=true;
            }else{
                maggiore=false;
            }
            ft_old=ft;
            assertEquals(true,maggiore);
        }
        ft_old = 0;
        h.setDifficulty("difficult");
        for(int i=0;i<10;i++){ 
            h.setpCorrect(i);
            h.setpWrong(10-i);  


            Double ft = ftw.calculateFitness(true, h);
            System.out.println("fitness: "+ft);

            if(ft>=ft_old){
                maggiore=true;
            }else{
                maggiore=false;
            }
            ft_old=ft;
            assertEquals(true,maggiore);
        }
        
    }
    
    @Test
    public void testFitnessValueTimeEffect() {
        System.out.println("fitness TIME testing");
        FitnessWeightController ftw = new FitnessWeightController();
        
        boolean maggiore = true;
        double ft_old = 100;
        
        Double pTime = 10.0;
        int pCorrect = 10;
        int pMissed = 0;
        int pWrong = 0;
        String difficulty = "easy";
        History h=new History();
        h.setExid(1);
        h.setPassed(true);
        h.setUserid(0);
        h.setMaxtime((double)60);
               
        h.setpTime(pTime);
        h.setpCorrect(pCorrect);
        h.setpMissed(pMissed);
        h.setpWrong(pWrong);        
        h.setDifficulty(difficulty);
        
        String d[]=new String[]{"easy","medium"};
        
        for(int i=0;i<60;i++){ 
            h.setpTime((double)i);

            Double ft = ftw.calculateFitness(true, h);
            System.out.println("fitness time ["+i+"]: "+ft);

            maggiore = ft<=ft_old;
            ft_old=ft;
            assertEquals(true,maggiore);
        }
    }
    
    @Test
    public void testFitnessValueTimeWrong() {
        System.out.println("fitness TIME WRONG testing");
        FitnessWeightController ftw = new FitnessWeightController();
        
        boolean maggiore = true;
        
        Double pTime = 10.0;
        int pCorrect = 10;
        int pMissed = 0;
        int pWrong = 0;
        String difficulty = "easy";
        History h=new History();
        h.setExid(1);
        h.setPassed(true);
        h.setUserid(0);
        h.setMaxtime((double)60);
               
        h.setpTime(pTime);
        h.setpCorrect(pCorrect);
        h.setpMissed(pMissed);
        h.setpWrong(pWrong);        
        h.setDifficulty(difficulty);
        
        String d[]=new String[]{"easy","medium"};
        
        for(int i=0;i<60;i++){
            h.setpCorrect(6);
            h.setpWrong(5);
            h.setpTime((double)i);
            Double ft = ftw.calculateFitness(true, h);
            
            h.setpWrong(6);
            h.setpCorrect(5);
            Double ft2 = ftw.calculateFitness(true, h);
            
            System.out.println("fitness wrong ["+i+"]: ft1:"+ft+" ft2:"+ft2);

            if(ft>ft2){
                maggiore=true;
            }else{
                maggiore=false;
            }
            assertEquals(true,maggiore);
        }
    }
    /*
    @Test
    public void testBrain() {
        
        System.out.println("Sto testando il cervello!");
        PddlBrainService serv = new PddlBrainService();
        String s= serv.thinkSolution();
        boolean existsPlan = false;
        if(s.equals("plan not found"))
            existsPlan=false;
        else
            existsPlan=true;
        assertEquals(true,existsPlan);;
    }*/
}
