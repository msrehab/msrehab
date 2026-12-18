/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package newpackage;

import it.unibo.msrehab.PddlBrainService;
import it.unibo.msrehab.PddlBrainService;
import it.unibo.msrehab.PddlBrainService;
import it.unibo.msrehab.PddlBrainService;
import it.unibo.msrehab.PddlBrainService;
import it.unibo.msrehab.model.Environment;
import it.unibo.msrehab.model.PDDLGoal;
import it.unibo.msrehab.model.PDDLGoalBuilder;
import it.unibo.msrehab.model.PDDLMap;
import it.unibo.msrehab.model.Problem;
import it.unibo.msrehab.model.controller.PDDLEnvironmentController;
import java.util.ArrayList;
import java.util.List;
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
public class PddlBrainTest {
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
    public void testMap(){
        PDDLEnvironmentController pec=new PDDLEnvironmentController();
        Environment pe=pec.getRecord(1);
        PDDLMap m=new PDDLMap(pe);
        System.out.println(m.toString());
        assertEquals(true,true);;
    }
    
    @Test
    public void testGoalIndex(){
        PDDLEnvironmentController pec=new PDDLEnvironmentController();
        Environment pe=pec.getRecord(1);
        PDDLMap m=new PDDLMap(pe);
        System.out.println(m.toString());
        PDDLGoalBuilder gb=new PDDLGoalBuilder(m);
        
        List<PDDLGoal> goals=new ArrayList<>();
        
        goals.add(gb.buildGoal());
        goals.add(new PDDLGoal("(be casa)"));
        goals.add(gb.buildGoal());
        goals.add(gb.buildGoal());
        
        //assertEquals(1,goals.indexOf(new PDDLGoal("(be casa)")));
    }
    
    @Test
    public void testGoalChange(){
        
        /*PDDLEnvironmentController pec=new PDDLEnvironmentController();
        Environment pe=pec.getRecord(1);
        PDDLMap.r=new Random(125);
        PDDLMap m=new PDDLMap(pe);
        System.out.println(m.toString());
        PDDLGoalBuilder gb=new PDDLGoalBuilder(m);
        int count=0;
        for(int i=0;i<1000;i++){
            PDDLGoal g=gb.buildGoal();
            if((g!=null)&&(g.getHead().contains("got-in-change"))){
                System.out.println(g);
                count++;
            }
        }
        
        assertTrue(count>0);*/
    }
    
    @Test
    public void testGoalDistance(){
        List<PDDLGoal> goals=new ArrayList<PDDLGoal>();
        List<PDDLGoal> goals_sim=new ArrayList<PDDLGoal>();
        goals.add(new PDDLGoal("(be casa)"));
        goals_sim.add(new PDDLGoal("(be-at casa p20)"));
        goals_sim.add(new PDDLGoal("(be-at2 stazione casa p16)"));
        goals.add(new PDDLGoal("(be-at2 stazione casa p16)"));
        goals_sim.add(new PDDLGoal("(be-at casa p23)"));
        goals.add(new PDDLGoal("(got gelato)"));
        goals_sim.add(new PDDLGoal("(got-at gelato gelateria p29)"));
        goals.add(new PDDLGoal("(got-at mobili supermercato p29)"));
        goals.add(new PDDLGoal("(got-at fragole supermercato p45)"));
        goals_sim.add(new PDDLGoal("(got-at mobili supermercato p33)"));
        goals.add(new PDDLGoal("(got denaro)"));
        goals.add(new PDDLGoal("(stand-2h casa)"));
        goals_sim.add(new PDDLGoal("(stand-4h casa)"));
        
        
        for(int i=0;i<goals.size();i++){
            for(int j=0;j<goals.size();j++){
                if(i==j){
                    System.out.println(goals.get(i)+" == "+goals.get(j)+" "+goals.get(i).calculateSimilarity(goals.get(j)));
                    boolean b =goals.get(i).calculateSimilarity(goals.get(j))>0;
                    System.out.println(b);
                    assertTrue(b);
                }else{
                    System.out.println(goals.get(i)+" =!= "+goals.get(j));
                    assertEquals(goals.get(i).calculateSimilarity(goals.get(j)),0);
                }
            }
        }
        
        for(int i=0;i<goals_sim.size();i++){
            
            int idx=PDDLGoal.indexOfSimilarGoal(goals, goals_sim.get(i));
            System.out.println(goals_sim.get(i)+" cerco: "+idx);
            assertTrue(idx!=-1);
        }
        
    }
    /*@Test
    public void testBrain() {
        
        System.out.println("Sto testando il cervello!");
        Random r=new Random(1);
        PDDLPlace.r=r;
        PDDLMap.r=r;
        PDDLGoalBuilder.r=r;
        PDDLProblemBuilder p=new PDDLProblemBuilder(2);
        PDDLproblem p1=p.build();
        String s= p1.thinkSolution();
        boolean existsPlan = false;
        if(s.equals("plan not found"))
            existsPlan=false;
        else
            existsPlan=true;
        assertEquals(true,existsPlan);;
    }*/
    @Test
    public void testGeneratingProblem(){
        boolean plan=true;
        int numberOfProblem=0;
        int minNumberOfGoal=2;
        int maxNumberOfGoal=10;
        for(int j=0;j<numberOfProblem;j++){
            for(int i=minNumberOfGoal;i<maxNumberOfGoal;i++){
                try{
                Problem q=PddlBrainService.generateProblemFromNumberOfGoals(i, 1);
                System.out.println("Generato problema: \nid:"+q.getId()+"\ndiff:"+q.getDifficulty());                
                }catch(Exception e){
                    System.out.println("ERRORE");
                    e.printStackTrace();
                    plan=false;
                }
            }
        }
        assertEquals(true,plan);
    }
    
}
