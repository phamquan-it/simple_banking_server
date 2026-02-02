/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solution;

import entities.UserGroups;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author phamquan
 */
@Stateless
public class UserGroupsFacade extends AbstractFacade<UserGroups> implements solution.UserGroupsFacadeRemote {

    @PersistenceContext(unitName = "banking_modulePU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public UserGroupsFacade() {
        super(UserGroups.class);
    }
    
}
