package com.primenready.spring.repository;

import com.primenready.spring.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Parameter;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.web.servlet.tags.Param;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
@SuppressWarnings("unchecked")
public class UserProcedureRepository {

    private final EntityManager entityManager;

    public User createUser(String username, String email, String password, Integer age) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("create_user", User.class);

        query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(3, String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(4, Integer.class, ParameterMode.IN);

        query.setParameter(1, username);
        query.setParameter(2, email);
        query.setParameter(3, password);
        query.setParameter(4, age);

        List<User> result = query.getResultList();
        return result.get(0);
    }

    public List<User> getAllActiveUsers() {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("get_all_active_users", User.class);
        return query.getResultList();
    }

    public Optional<User> getActiveUserById(Integer id) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("get_active_user_by_id", User.class);

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.setParameter(1, id);

        List<User> result = query.getResultList();
        return result.stream().findFirst();
    }

    public Optional<User> getActiveUserByUsername(String username) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("get_active_user_by_username", User.class);

        query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
        query.setParameter(1, username);

        List<User> result = query.getResultList();
        return result.stream().findFirst();
    }

    public Optional<User> getActiveUserByUsernameOrEmail(String usernameOrEmail) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("get_active_user_by_username_or_email", User.class);

        query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
        query.setParameter(1, usernameOrEmail);

        List<User> result = query.getResultList();
        return result.stream().findFirst();
    }

    public Boolean userExistsByEmail(String email) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("user_exists_by_email");

        query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
        query.setParameter(1, email);

        Number result = (Number) query.getSingleResult();
        return result.intValue() == 1;
    }

    public Boolean userExistsByUsername(String username) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("user_exists_by_username");

        query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
        query.setParameter(1, username);

        Number result = (Number) query.getSingleResult();
        return result.intValue() == 1;
    }

    public Optional<User> updateUser(Integer id, String username, String email, Integer age) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("update_user", User.class);

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(3, String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(4, Integer.class, ParameterMode.IN);

        query.setParameter(1, id);
        query.setParameter(2, username);
        query.setParameter(3, email);
        query.setParameter(4, age);

        List<User> result = query.getResultList();
        return result.stream().findFirst();
    }

    public void softDeleteUser(Integer id) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("soft_delete_user");

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.setParameter(1, id);

        query.execute();
    }

    public Optional<User> changePassword(Integer id, String password) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("change_user_password", User.class);

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, String.class, ParameterMode.IN);

        query.setParameter(1, id);
        query.setParameter(2, password);

        List<User> result = query.getResultList();
        return result.stream().findFirst();
    }

}