/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package solution;

import entities.UserSessions;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author phamquan
 */
@Remote
public interface UserSessionsFacadeRemote {

    void create(UserSessions userSessions);

    void edit(UserSessions userSessions);

    void remove(UserSessions userSessions);

    UserSessions find(Object id);

    List<UserSessions> findAll();

    List<UserSessions> findRange(int[] range);

    int count();
    
}
