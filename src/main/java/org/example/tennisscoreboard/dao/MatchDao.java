package org.example.tennisscoreboard.dao;

import java.util.ArrayList;
import java.util.List;
import org.example.tennisscoreboard.config.HibernateConfig;
import org.example.tennisscoreboard.model.MatchEntity;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class MatchDao {
    private SessionFactory getSessionFactory() {
        return HibernateConfig.getINSTANCE().getSessionFactory();
    }

    public void save(MatchEntity match) {
        Transaction transaction = null;
        try {
            Session session = getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();
            session.persist(match);
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public long getTotalCount() {
        Transaction transaction = null;
        try {
            Session session = getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();
            String hql = "select count(*) from MatchEntity";
            Query<Long> query = session.createQuery(hql, Long.class);
            Long count = query.uniqueResult();
            transaction.commit();
            return count != null ? count : 0;
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public long getTotalCountByPlayerName(String playerName) {
        Transaction transaction = null;
        try {
            Session session = getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();
            String hql = "select count(*) from MatchEntity e where e.playerEntity1.name like :playerName " +
                    "OR e.playerEntity2.name like :playerName";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("playerName", "%" + playerName + "%");
            Long count = query.uniqueResult();
            transaction.commit();
            return count != null ? count : 0;
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public List<MatchEntity> findAll(int currentPageNumber, int pageSize) {
        List<MatchEntity> matches;
        Transaction transaction = null;
        try {
            Session session = getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();
            currentPageNumber--;
            String hql = "from MatchEntity";
            Query<MatchEntity> query = session.createQuery(hql, MatchEntity.class);
            query.setFirstResult(currentPageNumber * pageSize);
            query.setMaxResults(pageSize);
            matches = query.list();
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
        return matches;
    }

    public List<MatchEntity> findByPlayerName(String playerName, int currentPageNumber, int pageSize) {
        List<MatchEntity> matches = new ArrayList<>();

        if (playerName == null) {
            return matches;
        }
        Transaction transaction = null;
        try {
            Session session = getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();
            currentPageNumber--;
            String hql = "from MatchEntity e where e.playerEntity1.name like :playerName " +
                    "OR e.playerEntity2.name like :playerName";
            Query<MatchEntity> query = session.createQuery(hql, MatchEntity.class)
                    .setParameter("playerName", "%" + playerName + "%");
            query.setFirstResult(currentPageNumber * pageSize);
            query.setMaxResults(pageSize);
            matches = query.list();
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
        return matches;
    }
}
