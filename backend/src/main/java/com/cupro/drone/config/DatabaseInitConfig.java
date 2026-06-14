/**
 * 数据库初始化配置类
 * 
 * 使用Spring的DataSourceInitializer来初始化数据库表结构。
 * 根据配置的数据源类型，自动加载并执行schema.sql脚本。
 */
package com.cupro.drone.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.DataSourceInitializer;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

import javax.sql.DataSource;

/**
 * 数据库初始化配置类
 * 
 * @Configuration 标记为配置类
 */
@Configuration
public class DatabaseInitConfig {

    /**
     * 日志记录器
     */
    private static final Logger logger = LoggerFactory.getLogger(DatabaseInitConfig.class);

    /**
     * 数据源URL，从配置文件中读取
     */
    @Value("${spring.datasource.url}")
    private String datasourceUrl;

    /**
     * 创建DataSourceInitializer Bean
     * 
     * 用于初始化数据库，执行SQL脚本创建表结构。
     * 只对SQLite数据库执行初始化。
     * 
     * @param dataSource 数据源对象
     * @return DataSourceInitializer实例
     */
    @Bean
    public DataSourceInitializer dataSourceInitializer(DataSource dataSource) {
        DataSourceInitializer initializer = new DataSourceInitializer();
        initializer.setDataSource(dataSource);
        
        // 如果是SQLite数据库，加载schema.sql脚本
        if (datasourceUrl != null && datasourceUrl.startsWith("jdbc:sqlite:")) {
            ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
            populator.addScript(new ClassPathResource("schema.sql"));
            populator.setContinueOnError(true);  // 如果表已存在，继续执行
            initializer.setDatabasePopulator(populator);
            logger.info("SQLite数据库初始化配置已加载");
        }
        
        return initializer;
    }
}