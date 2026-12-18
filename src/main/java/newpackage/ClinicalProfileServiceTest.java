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
//public class ProfileServiceTest {
//    
//    public ProfileServiceTest() {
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
//     * Test of newProfile method, of class ProfileService.
//     */
//    @Test
//    public void testNewProfile() {
//        System.out.println("newProfile");
//        String json = "{\n"
//                + "  \"photo\": \"/newProfile\",\n"
//                + "  \"surname\": \"newProfile\",\n"
//                + "  \"name\": \"newProfile\",\n"
//                + "  \"email\": \"newProfile.newProfile@newProfile.com\",\n"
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
//        expResult = HttpStatus.OK;       
//        result = profileServiceInstance.deleteProfile(Integer.parseInt(result.getBody()));
//        assertEquals(expResult, result.getStatusCode());
//        
//        expResult = HttpStatus.OK;       
//        result = MSRUserServiceInstance.deleteUser(userid);
//        assertEquals(expResult, result.getStatusCode());
//
//    }
//
//    /**
//     * Test of updateProfile method, of class ProfileService.
//     */
//    @Test
//    public void testUpdateProfile() {
//        System.out.println("updateProfile");
//        String json = "{\n"
//                + "  \"photo\": \"/updateProfile\",\n"
//                + "  \"surname\": \"updateProfile\",\n"
//                + "  \"name\": \"updateProfile\",\n"
//                + "  \"email\": \"updateProfile.updateProfile@updateProfile.com\",\n"
//                + "  \"password\": \"888888888\",\n"
//                + "  \"phone\": \"888888888\",\n"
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
//        ProfileService profileServiceInstance = new ProfileService();
//        expResult = HttpStatus.OK;
//        result = profileServiceInstance.newProfile(json);
//        assertEquals(expResult, result.getStatusCode());
//
//        int profileid = Integer.parseInt(result.getBody());
//        json = "{\n"
//                + "  \"id\": \""+result.getBody()+"\",\n"
//                + "  \"userid\": \""+userid+"\",\n"
//                + "  \"gender\": \"M\",\n"
//                + "  \"birthyear\": \"1999\",\n"
//                + "  \"diagnosysyear\": \"2010\",\n"
//                + "  \"educationyears\": \"20\",\n"
//                + "  \"mstype\": \"RRMS\",\n"
//                + "  \"tmtaraw\": \"10\",\n"
//                + "  \"tmtbraw\": \"16\",\n"
//                + "  \"mmseraw\": \"25\",\n"
//                + "  \"mfisp\": \"20\",\n"
//                + "  \"mfisc\": \"35\",\n"
//                + "  \"mfisps\": \"7\"\n"
//                + "}";
//        expResult = HttpStatus.OK;
//        result = profileServiceInstance.updateProfile(json);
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
//     * Test of deleteProfile method, of class ProfileService.
//     */
//    @Test
//    public void testDeleteProfile() {
//        System.out.println("deleteProfile");
//        String json = "{\n"
//                + "  \"photo\": \"/deleteProfile\",\n"
//                + "  \"surname\": \"deleteProfile\",\n"
//                + "  \"name\": \"deleteProfile\",\n"
//                + "  \"email\": \"deleteProfile.deleteProfile@deleteProfile.com\",\n"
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
//        ProfileService profileServiceInstance = new ProfileService();
//        expResult = HttpStatus.OK;
//        result = profileServiceInstance.newProfile(json);
//        assertEquals(expResult, result.getStatusCode());
//
//        Integer profileid = Integer.parseInt(result.getBody());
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
