package org.example.policeverification01.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
@RequiredArgsConstructor
public class DataSourceConfig {

    @Autowired
    private ApplicationConfig appConfig;

    @Bean
    public DataSource dataSource() {
        return DataSourceBuilder.create()
                .url(appConfig.getDatasource().getUrl())
                .username(appConfig.getDatasource().getUsername())
                .password(appConfig.getDatasource().getPassword())
                .driverClassName(appConfig.getDatasource().getDriverClassName())
                .build();
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
