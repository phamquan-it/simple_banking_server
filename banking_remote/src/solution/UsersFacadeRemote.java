/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package solution;

import entities.Users;
import java.util.List;
import javax.ejb.Remote;
import solution.dto.PaginatedResult;
import solution.dto.UsersDTO;

/**
 *
 * @author phamquan
 */
@Remote
public interface UsersFacadeRemote {

    void create(Users users);

    void edit(Users users);

    void remove(Users users);

    Users find(Object id);

    List<Users> findAll();

    List<Users> findRange(int[] range);

    int count();

    public Users findByUsername(String username);

    public PaginatedResult<UsersDTO> findPaginated(int pageIndex, int pageSize);

    public Users findByIdWithRelations(Integer userId);
}
