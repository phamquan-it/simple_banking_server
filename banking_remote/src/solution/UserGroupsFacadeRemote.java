/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package solution;

import entities.UserGroups;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author phamquan
 */
@Remote
public interface UserGroupsFacadeRemote {

    void create(UserGroups userGroups);

    void edit(UserGroups userGroups);

    void remove(UserGroups userGroups);

    UserGroups find(Object id);

    List<UserGroups> findAll();

    List<UserGroups> findRange(int[] range);

    int count();
    
}
