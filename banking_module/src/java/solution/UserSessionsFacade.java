/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solution;

import entities.UserSessions;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author phamquan
 */
@Stateless(mappedName = "UserSessionsFacade")
public class UserSessionsFacade extends AbstractFacade<UserSessions> implements solution.UserSessionsFacadeRemote {

    @PersistenceContext(unitName = "banking_modulePU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public UserSessionsFacade() {
        super(UserSessions.class);
    }
    
}
