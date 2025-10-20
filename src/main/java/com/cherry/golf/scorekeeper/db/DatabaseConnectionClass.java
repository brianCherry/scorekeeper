package com.cherry.golf.scorekeeper.db;

import javax.sql.DataSource;

import com.mysql.jdbc.jdbc2.optional.MysqlDataSource;

import org.apache.commons.dbcp.BasicDataSource;

/**
 * TODO - Fill in description.
 */
public class DatabaseConnectionClass {
	public static DataSource getDataSource() {

		BasicDataSource ds = new BasicDataSource();
		ds.setDriverClassName(MysqlDataSource.class.getName());
		ds.setUrl("jdbc:mysql://localhost:3306/TestDB");
		ds.setUsername("root");
		ds.setPassword("");
		return ds;
	}

}
