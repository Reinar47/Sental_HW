package ru.sental.mainmodulespringsecurity.config;

import liquibase.integration.spring.SpringLiquibase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = {
        "ru.sental.mainmodulespringsecurity.service",
        "ru.sental.mainmodulespringsecurity.repository",
        "ru.sental.mainmodulespringsecurity.mapper",
        "ru.sental.mainmodulespringsecurity.utils",
        "ru.sental.mainmodulespringsecurity.config.security"
})
@PropertySource("classpath:application.properties")
public class RootConfig {


    @Bean
    public DataSource dataSource(Environment env) {

        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setUrl(env.getProperty("PSQL_DATASOURCE_URL", "jdbc:postgresql://localhost:5432/senla_db"));
        ds.setUsername(env.getProperty("PSQL_DATASOURCE_USERNAME", "postgres"));
        ds.setPassword(env.getProperty("PSQL_DATASOURCE_PASSWORD", "Caruman4747"));
        ds.setDriverClassName("org.postgresql.Driver");
        return ds;
    }

    @Bean
    public Properties systemProperties(Environment env) {
        Properties props = new Properties();
        props.setProperty("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        props.setProperty("hibernate.hbm2ddl.auto", env.getProperty("HIBERNATE_DDL_AUTO", "validate"));
        props.setProperty("hibernate.format_sql", "true");
        return props;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource,
                                                                       SpringLiquibase liquibase,
                                                                       Properties systemProperties) {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource);
        em.setPackagesToScan("ru.sental.mainmodulespringsecurity.model.entity");
        em.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        em.setJpaProperties(systemProperties);
        return em;
    }


    @Bean
    public JpaTransactionManager transactionManager(LocalContainerEntityManagerFactoryBean emf) {
        return new JpaTransactionManager(emf.getObject());
    }

    @Bean
    public SpringLiquibase liquibase(DataSource dataSource) {
        SpringLiquibase liquibase = new SpringLiquibase();
        liquibase.setDataSource(dataSource);
        liquibase.setChangeLog("classpath:db.migration/changelog-master.xml");
        liquibase.setShouldRun(true);
        return liquibase;
    }

    @Bean
    public static PropertySourcesPlaceholderConfigurer propertyPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }

}
