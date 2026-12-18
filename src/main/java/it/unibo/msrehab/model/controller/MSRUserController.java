/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibo.msrehab.model.controller;

import it.unibo.msrehab.model.MSRUser;
import it.unibo.msrehab.util.SendMail;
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

public class MSRUserController {

    private EntityManagerFactory emf;
    private String peristenceUnit = "DEFAULT_PU";
    private static final Logger logger = LoggerFactory.getLogger(MSRUserController.class);

    public MSRUserController() {
    }

    /**
     *
     * @param persistenceUnit the name of the peristenceunit
     */
    public MSRUserController(String persistenceUnit) {
        this.peristenceUnit = persistenceUnit;
    }

    private EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(this.peristenceUnit);
        }
        return emf.createEntityManager();
    }

    /**
     * Finds a user record in the DB, given the user id
     * 
     * @param id the id of the record
     * 
     * @return the record itself
     */
    public MSRUser getRecord(Integer id) {
        logger.info("Fetching user record...");
        EntityManager em = getEntityManager();
        MSRUser user = em.find(MSRUser.class, id);
        logger.info("...Finish fetching user record");
        em.close();
        return user;
    }

    /**
     * Finds a user record in the database, given email and password
     * 
     * @param email the email of the user
     * @param password the password of the user
     * 
     * @return the user if the email is found in the database and the password
     * is valid, null otherwise
     */
    public MSRUser findRecord(String email, String password) {
        logger.info("Fetching user by email and password...");
        MSRUser user;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("User.find", MSRUser.class)
                            .setParameter("email", email)
                            .setMaxResults(1);
            //String md5pwd = DigestUtils.md5DigestAsHex(password.getBytes());
            user = (MSRUser) query.getSingleResult();
            //if (!user.getPassword().equals(md5pwd)) {
            if (!user.getPassword().equals(password)) {
                logger.warn("... Password not valid");
                return null;
            }
            else {
                logger.info(
                    "... Finish fetching user by email and password");
                return user;
            }
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }

    }
    
    
    //aggunto per username
    public MSRUser findRecordByUsername(String username, String password) {
        logger.info("Fetching user by id and password...");
        MSRUser user;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("User.findByUsername", MSRUser.class)
                            .setParameter("username", username)
                            .setMaxResults(1);
            //String md5pwd = DigestUtils.md5DigestAsHex(password.getBytes());
            user = (MSRUser) query.getSingleResult();
            //if (!user.getPassword().equals(md5pwd)) {
            if (!user.getPassword().equals(password)) {
                logger.warn("... Password not valid");
                return null;
            }
            else {
                logger.info(
                    "... Finish fetching user by id and password");
                return user;
            }
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }

    }
    

    public MSRUser findRecordById(Integer id, String password) {
        logger.info("Fetching user by id and password...");
        MSRUser user;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("User.findById", MSRUser.class)
                            .setParameter("id", id)
                            .setMaxResults(1);
            //String md5pwd = DigestUtils.md5DigestAsHex(password.getBytes());
            user = (MSRUser) query.getSingleResult();
            //if (!user.getPassword().equals(md5pwd)) {
            if (!user.getPassword().equals(password)) {
                logger.warn("... Password not valid");
                return null;
            }
            else {
                logger.info(
                    "... Finish fetching user by id and password");
                return user;
            }
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }

    }
    
    public MSRUser findRecordByEmail(String email) {
        logger.info("Fetching user by email...");
        MSRUser user;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("User.findByEmail", MSRUser.class)
                            .setParameter("email", email);
            user = (MSRUser) query.getSingleResult();
            //if (!user.getPassword().equals(md5pwd)) {
            if (!user.getEmail().equals(email)) {
                logger.warn("... email not valid");
                return null;
            }
            else {
                logger.info(
                    "... Finish fetching user by email");
                return user;
            }
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }

    }

    /**
     * Adds a new user record to the database by converting the password with md5 hex
     *
     * @param record the new record to be added to the database
     * 
     * @return the user id if the user was successfully add, -1 otherwise
     */
    public int addRecord(MSRUser record) {
        logger.info("Start adding single user record...");
        EntityManager em = getEntityManager();
        
        boolean sendMail=false;
        String pwd = "";
        try {
            em.getTransaction().begin();
            em.persist(record);
            em.getTransaction().commit();
            logger.info("...Finish adding single user record");
            if(sendMail) {
                SendMail.sendPassword(record.getEmail(), pwd);
            }

            return record.getId();
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error("MSRUser persistence error: "+ex.getMessage());
            return -1;
        } finally {
            em.close();
        }

    }

    /**
     * Updates a user record
     *
     * @param user the updated record
     * 
     * @return 1 if the update succeeds, -1 otherwise
     */
    public int updateRecord(MSRUser user) {
        logger.info("Start updating user record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            MSRUser data = em.find(user.getClass(), user.getId());
            //aggiunto per username
            if (user.getUsername() != null) {
                data.setUsername(user.getUsername());
            }
            if (user.getEmail() != null) {
                data.setEmail(user.getEmail());
            }
            if (user.getPassword() != null) {
                //data.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
                data.setPassword(user.getPassword());
            }
            if (user.getName() != null) {
                data.setName(user.getName());
            }
            if (user.getSurname() != null) {
                data.setSurname(user.getSurname());
            }
            if (user.getPhone() != null) {
                data.setPhone(user.getPhone());
            }
            if (user.getPhoto() != null) {
                data.setPhoto(user.getPhoto());
            }
            if (user.getMsrrole() != null) {
                data.setMsrrole(user.getMsrrole());
            }
            if (user.getGid()!= null) {
                data.setGid(user.getGid());
            }
            if (user.getCid()!= null) {
                data.setCid(user.getCid());
            }
            
            em.getTransaction().commit();
            logger.info("...Finish updating user record");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while updating user record: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    /**
     * Deletes a user record
     * 
     * @param user the record to be deleted
     * 
     * @return 1 if the deletion succeeds, -1 otherwise
     */
    public int deleteRecord(MSRUser user) {
        logger.info("Start deleting user record ...");
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            MSRUser data = em.find(user.getClass(), user.getId());
            em.remove(data);
            em.getTransaction().commit();
            logger.info("...Finish deleting user record");
            return 1;
        } catch (PersistenceException ex) {
            /* TODO try again after 3 secs */
            logger.error(".. error while deteting user record: " + ex.getMessage());
            return -1;
        } finally {
            em.close();
        }
    }

    public List<MSRUser> findAllPatients() {
        logger.info("Fetching all patients...");
        List<MSRUser> userList;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("User.findAllPatients", MSRUser.class)
                    .setParameter("msrrole", MSRUser.RoleValue.PATIENT);
            userList = query.getResultList();
            return userList;
            
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<MSRUser> findAllPatientsInGroup(Integer gid) {
        logger.info("Fetching all patients in group: " + gid);
        List<MSRUser> userList;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("User.findAllPatientsInGroup", MSRUser.class)
                    .setParameter("msrrole", MSRUser.RoleValue.PATIENT)
                    .setParameter("gid", gid);
            userList = query.getResultList();
            return userList;
            
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<MSRUser> findAllPatientsNotInGroups() {
        logger.info("Fetching all patients not in groups");
        List<MSRUser> userList;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("User.findAllPatientsNotInGroups", MSRUser.class)
                    .setParameter("msrrole", MSRUser.RoleValue.PATIENT);
            userList = query.getResultList();
            return userList;
            
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRUser> findAllPatientsNotInGroupsInCenter(Integer centerId) {
        logger.info("Fetching all patients not in groups");
        List<MSRUser> userList;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("User.findAllPatientsNotInGroupsInCenter", MSRUser.class)
                            .setParameter("msrrole", MSRUser.RoleValue.PATIENT)
                            .setParameter("cid", centerId);
            userList = query.getResultList();
            return userList;
            
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    public List<MSRUser> findAllPatientsInCenter(Integer centerId) {
        logger.info("Fetching all patients in a center");
        List<MSRUser> userList;
        EntityManager em = getEntityManager();
        try {
            Query query =
                    em.createNamedQuery("User.findAllPatientsInCenter", MSRUser.class)
                    .setParameter("msrrole", MSRUser.RoleValue.PATIENT)
                    .setParameter("cid", centerId);
            userList = query.getResultList();
            return userList;
            
        } catch (NoResultException ex) {
            logger.error("... Error while fetching user from db: "
                    +ex.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    

}
