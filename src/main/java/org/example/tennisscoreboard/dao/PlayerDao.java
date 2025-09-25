package org.example.tennisscoreboard.dao;

import java.util.List;
import java.util.Optional;
import org.example.tennisscoreboard.config.HibernateConfig;
import org.example.tennisscoreboard.exception.PlayerAlreadyExistsException;
import org.example.tennisscoreboard.model.PlayerEntity;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.exception.ConstraintViolationException;

public class PlayerDao {
    private SessionFactory getSessionFactory() {
        return HibernateConfig.getINSTANCE().getSessionFactory();
    }

    public PlayerEntity save(PlayerEntity playerEntity) {
        Transaction transaction = null;
        try {
            Session session = getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();
            session.persist(playerEntity);
            transaction.commit();
            return playerEntity;
        } catch (ConstraintViolationException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new PlayerAlreadyExistsException("Player with name " + playerEntity.getName() + " already exists",
                    playerEntity.getName());
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public List<PlayerEntity> getAll() {
        List<PlayerEntity> playerEntities;
        Transaction transaction = null;
        try {
            Session session = getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();
            playerEntities = session.createQuery("from PlayerEntity", PlayerEntity.class).list();
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
        return playerEntities;
    }

    public Optional<PlayerEntity> findByName(String name) {
        Optional<PlayerEntity> maybePlayer;

        Transaction transaction = null;
        try {
            Session session = getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();
            maybePlayer = session.createQuery("from PlayerEntity where name = :name", PlayerEntity.class)
                    .setParameter("name", name)
                    .uniqueResultOptional();
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
        return maybePlayer;
    }
}
