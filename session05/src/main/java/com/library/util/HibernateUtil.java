package com.library.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class HibernateUtil {
    private HibernateUtil() {}

    public static SessionFactory buildSessionFactory(boolean secondLevelCache, boolean showSql) {
        Configuration configuration = new Configuration().configure();
        configuration.setProperty("hibernate.cache.use_second_level_cache",
                Boolean.toString(secondLevelCache));
        configuration.setProperty("hibernate.show_sql", Boolean.toString(showSql));
        configuration.setProperty("hibernate.format_sql", "true");
        configuration.setProperty("hibernate.generate_statistics", "true");
        if (!secondLevelCache) {
            configuration.setProperty("hibernate.cache.use_second_level_cache", "false");
        }
        return configuration.buildSessionFactory();
    }

    public static Long bookIdFromArgs(String[] args) {
        return args.length > 0 ? Long.parseLong(args[0]) : 1L;
    }
}
