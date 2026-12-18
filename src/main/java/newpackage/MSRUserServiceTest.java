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
//public class MSRUserServiceTest {
//    
//    public MSRUserServiceTest() {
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
//     * Test of newUser method, of class MSRUserService.
//     */
//    @Test
//    public void testNewUser() {
//        System.out.println("newUser");
//        String json = "{\n"
//                + "  \"photo\": \"/newUser\",\n"
//                + "  \"surname\": \"newUser\",\n"
//                + "  \"name\": \"newUser\",\n"
//                + "  \"email\": \"newUser.newUser@newUser.com\",\n"
//                + "  \"password\": \"999999999\",\n"
//                + "  \"phone\": \"999999999\",\n"
//                + "  \"msrrole\": \"ADMIN\"\n"
//                + "}";
//        MSRUserService instance = new MSRUserService();
//        HttpStatus expResult = HttpStatus.OK;
//        ResponseEntity<String> result = instance.newUser(json);
//        assertEquals(expResult, result.getStatusCode());
//        System.out.println("New user: " + json);
//        
//        Integer userid = Integer.parseInt(result.getBody());
//        expResult = HttpStatus.OK;
//        result = instance.deleteUser(userid);
//        assertEquals(expResult, result.getStatusCode());        
//    }
//
//    /**
//     * Test of updateUser method, of class MSRUserService.
//     */
//    @Test
//    public void testUpdateuser() {
//        System.out.println("updateUser");
//        String json = "{\n"
//                + "  \"photo\": \"/updateUser\",\n"
//                + "  \"surname\": \"updateUser\",\n"
//                + "  \"name\": \"updateUser\",\n"
//                + "  \"email\": \"updateUser.updateUser@updateUser.com\",\n"
//                + "  \"password\": \"777777777\",\n"
//                + "  \"phone\": \"777777777\",\n"
//                + "  \"msrrole\": \"PATIENT\"\n"
//                + "}";
//        MSRUserService instance = new MSRUserService();
//        HttpStatus expResult = HttpStatus.OK;
//        ResponseEntity<String> result = instance.newUser(json);
//        assertEquals(expResult, result.getStatusCode());
//        System.out.println("User: " + json);
//        
//        Integer userid = Integer.parseInt(result.getBody());        
//        
//        json = "{\n"
//                + "  \"id\": \""+result.getBody()+"\",\n"
//                + "  \"photo\": \"/updateUser-1\",\n"
//                + "  \"surname\": \"updateUser\",\n"
//                + "  \"name\": \"updateUser\",\n"
//                + "  \"email\": \"updateUser.updateUser@updateUser.com\",\n"
//                + "  \"password\": \"777777777\",\n"
//                + "  \"phone\": \"888888888\",\n"
//                + "  \"msrrole\": \"ADMIN\"\n"
//                + "}";
//        
//        expResult = HttpStatus.OK;
//        result = instance.updateUser(json);
//        assertEquals(expResult, result.getStatusCode());
//        System.out.println("Updated user: " + json);
//        
//        expResult = HttpStatus.OK;
//        result = instance.deleteUser(userid);
//        assertEquals(expResult, result.getStatusCode());        
//    }
//
//    /**
//     * Test of deleteUser method, of class MSRUserService.
//     */
//    @Test
//    public void testDeleteuser() {
//        System.out.println("deleteUser");
//        String json = "{\n"
//                + "  \"photo\": \"/deleteUser\",\n"
//                + "  \"surname\": \"deleteUser\",\n"
//                + "  \"name\": \"deleteUser\",\n"
//                + "  \"email\": \"deleteUser.deleteUser@deleteUser.com\",\n"
//                + "  \"password\": \"666666666\",\n"
//                + "  \"phone\": \"666666666\",\n"
//                + "  \"msrrole\": \"PATIENT\"\n"
//                + "}";
//        MSRUserService instance = new MSRUserService();
//        HttpStatus expResult = HttpStatus.OK;
//        ResponseEntity<String> result = instance.newUser(json);
//        assertEquals(expResult, result.getStatusCode());
//        System.out.println("User: " + json);
//
//        Integer userid = Integer.parseInt(result.getBody());
//        expResult = HttpStatus.OK;
//        result = instance.deleteUser(userid);
//        assertEquals(expResult, result.getStatusCode());
//    }
//
////    /**
////     * Test of getUser method, of class MSRUserService.
////     */
////    @Test
////    public void testGetuser() {
////        System.out.println("getUser");
////        String json = "{\n"
////                + "  \"photo\": \"/getUser\",\n"
////                + "  \"surname\": \"getUser\",\n"
////                + "  \"name\": \"getUser\",\n"
////                + "  \"email\": \"getUser.getUser@getUser.com\",\n"
////                + "  \"password\": \"555555555\",\n"
////                + "  \"phone\": \"555555555\",\n"
////                + "  \"msrrole\": \"PATIENT\"\n"
////                + "}";
////        MSRUserService instance = new MSRUserService();
////        HttpStatus expResult = HttpStatus.OK;
////        ResponseEntity<String> result = instance.newUser(json);
////        assertEquals(expResult, result.getStatusCode());
////        System.out.println("User: " + json);        
////        
////        Integer userid = Integer.parseInt(result.getBody());
////
////        String email = "getUser.getUser@getUser.com";
////        String password = "555555555";
////        expResult = HttpStatus.OK;
////        result = instance.getUser(email, password);
////        assertEquals(expResult, result.getStatusCode());
////        
////        expResult = HttpStatus.OK;
////        result = instance.deleteUser(userid);
////        assertEquals(expResult, result.getStatusCode());        
////    }
//    
//}
