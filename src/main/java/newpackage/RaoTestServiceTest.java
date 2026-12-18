package newpackage;

///*
// * To change this license header, choose License Headers in Project Properties.
// * To change this template file, choose Tools | Templates
// * and open the template in the editor.
// */
//package it.unibo.msrehab;
//
//import org.junit.After;
//import org.junit.AfterClass;
//import org.junit.Before;
//import org.junit.BeforeClass;
//import org.junit.Test;
//import static org.junit.Assert.*;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//
///**
// *
// * @author floriano
// */
//public class RaoTestServiceTest {
//    
//    public RaoTestServiceTest() {
//    }
//    
//    @BeforeClass
//    public static void setUpClass() {
//    }
//    
//    @AfterClass
//    public static void tearDownClass() {
//    }
//    
//    @Before
//    public void setUp() {
//    }
//    
//    @After
//    public void tearDown() {
//    }
//
//    /**
//     * Test of newRaoTest method, of class RaoTestService.
//     */
//    @Test
//    public void testNewRaoTest() {
//        System.out.println("newRaoTest");
//        String json = "{\n"
//                + "  \"photo\": \"/newRaoTest\",\n"
//                + "  \"surname\": \"newRaoTest\",\n"
//                + "  \"name\": \"newRaoTest\",\n"
//                + "  \"email\": \"newRaoTest.newRaoTest@newRaoTest.com\",\n"
//                + "  \"password\": \"999999999\",\n"
//                + "  \"phone\": \"999999999\",\n"
//                + "  \"msrrole\": \"ADMIN\"\n"
//                + "}";
//        MSRUserService MSRUserServiceInstance = new MSRUserService();
//        HttpStatus expResult = HttpStatus.OK;
//        ResponseEntity<String> result = MSRUserServiceInstance.newUser(json);
//        assertEquals(expResult, result.getStatusCode());
//        int userid = Integer.parseInt(result.getBody());
//        System.out.println("New user: " + json);
//        
//        json = "{\n"
//                + "  \"userid\": \""+userid+"\",\n"
//                + "  \"gender\": \"M\",\n"
//                + "  \"birthyear\": \"1969\",\n"
//                + "  \"educationyears\": \"15\",\n"
//                + "  \"mstype\": \"RRMS\",\n"
//                + "  \"tmtaraw\": \"10\",\n"
//                + "  \"tmtbraw\": \"16\",\n"
//                + "  \"mmseraw\": \"25\",\n"
//                + "  \"mfisp\": \"20\",\n"
//                + "  \"mfisc\": \"35\",\n"
//                + "  \"mfisps\": \"7\"\n"
//                + "}";
//        
//        ProfileService profileServiceInstance = new ProfileService();
//        expResult = HttpStatus.OK;
//        result = profileServiceInstance.newProfile(json);
//        assertEquals(expResult, result.getStatusCode());
//        
//        int profileid = Integer.parseInt(result.getBody());
//        
//        json = "{\n"
//                + "  \"examinator\": \"newRaoTest\",\n"
//                + "  \"profileid\": \""+profileid+"\",\n"
//                + "  \"srtltsraw\": \"1\",\n"
//                + "  \"srtcltrraw\": \"1\",\n"
//                + "  \"spart1036raw\": \"1\",\n"
//                + "  \"sdmtraw\": \"1\",\n"
//                + "  \"pasat3raw\": \"1\",\n"
//                + "  \"pasat2raw\": \"1\",\n"
//                + "  \"srtdraw\": \"1\",\n"
//                + "  \"spartdraw\": \"1\",\n"
//                + "  \"wlgraw\": \"1\"\n"
//                + "}";
//        RaoTestService raoTestServiceInstance = new RaoTestService();
//        expResult = HttpStatus.OK;
//        result = raoTestServiceInstance.newRaoTest(json);
//        assertEquals(expResult, result.getStatusCode());
//        
//        expResult = HttpStatus.OK;       
//        result = raoTestServiceInstance.deleteRaoTest(Integer.parseInt(result.getBody()));
//        assertEquals(expResult, result.getStatusCode());
//
//        expResult = HttpStatus.OK;       
//        result = profileServiceInstance.deleteProfile(profileid);
//        assertEquals(expResult, result.getStatusCode());
//        
//        expResult = HttpStatus.OK;       
//        result = MSRUserServiceInstance.deleteUser(userid);
//        assertEquals(expResult, result.getStatusCode());
//    }
//
//    /**
//     * Test of updateRaoTest method, of class RaoTestService.
//     */
//    @Test
//    public void testUpdateRaoTest() {
//        System.out.println("updateRaoTest");
//        String json = "{\n"
//                + "  \"photo\": \"/updateRaoTest\",\n"
//                + "  \"surname\": \"updateRaoTest\",\n"
//                + "  \"name\": \"updateRaoTest\",\n"
//                + "  \"email\": \"updateRaoTest.updateRaoTest@updateRaoTest.com\",\n"
//                + "  \"password\": \"999999999\",\n"
//                + "  \"phone\": \"999999999\",\n"
//                + "  \"msrrole\": \"ADMIN\"\n"
//                + "}";
//        MSRUserService MSRUserServiceInstance = new MSRUserService();
//        HttpStatus expResult = HttpStatus.OK;
//        ResponseEntity<String> result = MSRUserServiceInstance.newUser(json);
//        assertEquals(expResult, result.getStatusCode());
//        int userid = Integer.parseInt(result.getBody());
//        System.out.println("New user: " + json);
//        
//        json = "{\n"
//                + "  \"userid\": \""+userid+"\",\n"
//                + "  \"gender\": \"M\",\n"
//                + "  \"birthyear\": \"1969\",\n"
//                + "  \"educationyears\": \"15\",\n"
//                + "  \"mstype\": \"RRMS\",\n"
//                + "  \"tmtaraw\": \"10\",\n"
//                + "  \"tmtbraw\": \"16\",\n"
//                + "  \"mmseraw\": \"25\",\n"
//                + "  \"mfisp\": \"20\",\n"
//                + "  \"mfisc\": \"35\",\n"
//                + "  \"mfisps\": \"7\"\n"
//                + "}";
//        
//        ProfileService profileServiceInstance = new ProfileService();
//        expResult = HttpStatus.OK;
//        result = profileServiceInstance.newProfile(json);
//        assertEquals(expResult, result.getStatusCode());
//        
//        int profileid = Integer.parseInt(result.getBody());        
//        
//        json = "{\n"
//                + "  \"examinator\": \"updateRaoTest\",\n"
//                + "  \"profileid\": \""+profileid+"\",\n"
//                + "  \"srtltsraw\": \"1\",\n"
//                + "  \"srtcltrraw\": \"1\",\n"
//                + "  \"spart1036raw\": \"1\",\n"
//                + "  \"sdmtraw\": \"1\",\n"
//                + "  \"pasat3raw\": \"1\",\n"
//                + "  \"pasat2raw\": \"1\",\n"
//                + "  \"srtdraw\": \"1\",\n"
//                + "  \"spartdraw\": \"1\",\n"
//                + "  \"wlgraw\": \"1\"\n"
//                + "}";
//        RaoTestService raoTestServiceInstance = new RaoTestService();
//        expResult = HttpStatus.OK;
//        result = raoTestServiceInstance.newRaoTest(json);
//        assertEquals(expResult, result.getStatusCode());          
//        
//        int raotestid = Integer.parseInt(result.getBody());
//        json = "{\n"
//                + "  \"id\": \""+result.getBody()+"\",\n"
//                + "  \"examinator\": \"pluto\",\n"
//                + "  \"profileid\": \""+profileid+"\",\n"
//                + "  \"srtltsraw\": \"1\",\n"
//                + "  \"srtcltrraw\": \"1\",\n"
//                + "  \"spart1036raw\": \"1\",\n"
//                + "  \"sdmtraw\": \"2\",\n"
//                + "  \"pasat3raw\": \"1\",\n"
//                + "  \"pasat2raw\": \"1\",\n"
//                + "  \"srtdraw\": \"1\",\n"
//                + "  \"spartdraw\": \"1\",\n"
//                + "  \"wlgraw\": \"1\"\n"
//                + "}";
//        expResult = HttpStatus.OK;
//        result = raoTestServiceInstance.updateRaoTest(json);
//        assertEquals(expResult, result.getStatusCode());
//        
//        expResult = HttpStatus.OK;       
//        result = raoTestServiceInstance.deleteRaoTest(raotestid);
//        assertEquals(expResult, result.getStatusCode());
//
//        expResult = HttpStatus.OK;
//        result = profileServiceInstance.deleteProfile(profileid);
//        assertEquals(expResult, result.getStatusCode());
//        
//        expResult = HttpStatus.OK;       
//        result = MSRUserServiceInstance.deleteUser(userid);
//        assertEquals(expResult, result.getStatusCode());        
//    }
//
//    /**
//     * Test of deleteRaoTest method, of class RaoTestService.
//     */
//    @Test
//    public void testDeleteRaoTest() {
//        System.out.println("deleteRaoTest");
//        String json = "{\n"
//                + "  \"photo\": \"/deleteRaoTest\",\n"
//                + "  \"surname\": \"deleteRaoTest\",\n"
//                + "  \"name\": \"deleteRaoTest\",\n"
//                + "  \"email\": \"deleteRaoTest.deleteRaoTest@deleteRaoTest.com\",\n"
//                + "  \"password\": \"999999999\",\n"
//                + "  \"phone\": \"999999999\",\n"
//                + "  \"msrrole\": \"ADMIN\"\n"
//                + "}";
//        MSRUserService MSRUserServiceInstance = new MSRUserService();
//        HttpStatus expResult = HttpStatus.OK;
//        ResponseEntity<String> result = MSRUserServiceInstance.newUser(json);
//        assertEquals(expResult, result.getStatusCode());
//        int userid = Integer.parseInt(result.getBody());
//        System.out.println("New user: " + json);
//        
//        json = "{\n"
//                + "  \"userid\": \""+userid+"\",\n"
//                + "  \"gender\": \"M\",\n"
//                + "  \"birthyear\": \"1969\",\n"
//                + "  \"educationyears\": \"15\",\n"
//                + "  \"mstype\": \"RRMS\",\n"
//                + "  \"tmtaraw\": \"10\",\n"
//                + "  \"tmtbraw\": \"16\",\n"
//                + "  \"mmseraw\": \"25\",\n"
//                + "  \"mfisp\": \"20\",\n"
//                + "  \"mfisc\": \"35\",\n"
//                + "  \"mfisps\": \"7\"\n"
//                + "}";
//        
//        ProfileService profileServiceInstance = new ProfileService();
//        expResult = HttpStatus.OK;
//        result = profileServiceInstance.newProfile(json);
//        assertEquals(expResult, result.getStatusCode());
//        
//        int profileid = Integer.parseInt(result.getBody());        
//        
//        json = "{\n"
//                + "  \"examinator\": \"paperino\",\n"
//                + "  \"profileid\": \""+profileid+"\",\n"
//                + "  \"srtltsraw\": \"1\",\n"
//                + "  \"srtcltrraw\": \"1\",\n"
//                + "  \"spart1036raw\": \"1\",\n"
//                + "  \"sdmtraw\": \"1\",\n"
//                + "  \"pasat3raw\": \"1\",\n"
//                + "  \"pasat2raw\": \"1\",\n"
//                + "  \"srtdraw\": \"1\",\n"
//                + "  \"spartdraw\": \"1\",\n"
//                + "  \"wlgraw\": \"1\"\n"
//                + "}";
//        RaoTestService raoTestServiceInstance = new RaoTestService();
//        expResult = HttpStatus.OK;
//        result = raoTestServiceInstance.newRaoTest(json);
//        assertEquals(expResult, result.getStatusCode());        
//        
//        Integer raoTestId = Integer.parseInt(result.getBody());
//        expResult = HttpStatus.OK;       
//        result = raoTestServiceInstance.deleteRaoTest(raoTestId);
//        assertEquals(expResult, result.getStatusCode());
//        
//        expResult = HttpStatus.OK;
//        result = profileServiceInstance.deleteProfile(profileid);
//        assertEquals(expResult, result.getStatusCode());
//        
//        expResult = HttpStatus.OK;       
//        result = MSRUserServiceInstance.deleteUser(userid);
//        assertEquals(expResult, result.getStatusCode());
//        
//    }
//    
//}
