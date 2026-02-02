/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solution;

import entities.Users;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import solution.dto.PaginatedResult;
import solution.dto.UsersDTO;

/**
 *
 * @author phamquan
 */
@Stateless(mappedName = "UsersFacade")
public class UsersFacade extends AbstractFacade<Users> implements solution.UsersFacadeRemote {

    @PersistenceContext(unitName = "banking_modulePU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public UsersFacade() {
        super(Users.class);
    }

    @Override
    public Users findByUsername(String username) {
        try {
            return em.createNamedQuery("Users.findByUsername", Users.class)
                    .setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException e) {
            // Log info: user not found
            Logger.getLogger(UsersFacade.class.getName())
                    .log(Level.INFO, "No user found with username: {0}", username);
            return null;
        }
    }

    @Override
    public PaginatedResult<UsersDTO> findPaginated(int pageIndex, int pageSize) {
        // Fetch paginated users as DTO
        List<UsersDTO> users = em.createQuery(
                "SELECT NEW solution.dto.UsersDTO(u.userId, u.username, u.fullName, u.email, u.enabled) "
                + "FROM Users u ORDER BY u.userId DESC", UsersDTO.class)
                .setFirstResult((pageIndex - 1) * pageSize)
                .setMaxResults(pageSize)
                .getResultList();

        // Total count
        Long total = em.createQuery("SELECT COUNT(u) FROM Users u", Long.class)
                .getSingleResult();

        return new PaginatedResult<>(users, total, pageIndex, pageSize);
    }

    @Transactional
    @Override
    public Users findByIdWithRelations(Integer userId) {
        Users user = em.createQuery(
                "SELECT DISTINCT u FROM Users u LEFT JOIN FETCH u.accountsList WHERE u.userId = :id",
                Users.class)
                .setParameter("id", userId)
                .getSingleResult();
        user.getAccountsList().size();
        return user;
    }

}
