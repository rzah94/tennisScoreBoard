package org.example.tennisscoreboard.config;

import lombok.Getter;
import org.example.tennisscoreboard.model.MatchEntity;
import org.example.tennisscoreboard.model.PlayerEntity;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfig {
    @Getter
    private static final HibernateConfig INSTANCE = new HibernateConfig();
    @Getter
    private final SessionFactory sessionFactory;

    private HibernateConfig() {
        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(PlayerEntity.class);
        configuration.addAnnotatedClass(MatchEntity.class);
        this.sessionFactory = configuration.buildSessionFactory();
    }
}
