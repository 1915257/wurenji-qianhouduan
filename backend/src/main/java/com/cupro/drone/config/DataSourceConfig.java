/**
 * 数据源配置类
 * 
 * 负责SQLite数据库的初始化，包括创建数据库目录和初始化表结构。
 */
package com.cupro.drone.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * 数据源配置类
 * 
 * 在应用启动时初始化SQLite数据库。
 */
@Configuration
public class DataSourceConfig {

    /**
     * 日志记录器
     */
    private static final Logger logger = LoggerFactory.getLogger(DataSourceConfig.class);

    /**
     * 数据源URL，从配置文件中读取
     */
    @Value("${spring.datasource.url}")
    private String datasourceUrl;

    /**
     * 应用启动后执行初始化
     * 
     * 检查SQLite数据库文件是否存在，如果不存在则创建并初始化表结构。
     */
    @PostConstruct
    public void init() {
        // 只处理SQLite数据库
        if (datasourceUrl != null && datasourceUrl.startsWith("jdbc:sqlite:")) {
            // 提取数据库文件路径
            String dbPath = datasourceUrl.replace("jdbc:sqlite:", "");
            File dbFile = new File(dbPath);
            File parentDir = dbFile.getParentFile();
            
            // 创建数据库目录（如果不存在）
            if (parentDir != null && !parentDir.exists()) {
                boolean created = parentDir.mkdirs();
                if (created) {
                    logger.info("创建SQLite数据库目录: {}", parentDir.getAbsolutePath());
                }
            }
            
            // 如果数据库文件不存在，初始化数据库
            if (!dbFile.exists()) {
                initializeDatabase(dbPath);
            }
        }
    }

    /**
     * 初始化SQLite数据库
     * 
     * 创建数据库表结构，执行schema.sql脚本。
     * 
     * @param dbPath 数据库文件路径
     */
    private void initializeDatabase(String dbPath) {
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
             Statement stmt = conn.createStatement();
             InputStream is = getClass().getResourceAsStream("/schema.sql");
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            
            // 读取SQL脚本
            StringBuilder sql = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sql.append(line);
            }
            
            // 执行SQL脚本
            stmt.executeUpdate(sql.toString());
            logger.info("SQLite数据库表初始化成功");
            
        } catch (SQLException | IOException e) {
            logger.error("SQLite数据库初始化失败", e);
        }
    }
}