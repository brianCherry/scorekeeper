package com.cherry.golf.scorekeeper;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import com.cherry.golf.scorekeeper.domain.GolfCourse;
import com.mysql.jdbc.jdbc2.optional.MysqlConnectionPoolDataSource;

import org.jooq.impl.DSL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.DataSourceBuilder;

@SpringBootApplication
public class ScorekeeperApplication {



	public static void main(String[] args) {
		SpringApplication.run(ScorekeeperApplication.class, args);

		DataSource dataSource=DataSourceBuilder.create()
												.url("jdbc:mysql://localhost:3306/ScoreCardDB?useSSL=false")
												.username("root")
												.password("")
												.driverClassName(com.mysql.jdbc.Driver.class.getName())
												.type(MysqlConnectionPoolDataSource.class).build();


		try {
			getPeopleJava8(dataSource);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// SpringApplication.run(StatsController.class,args);
	}

	public static List getPeopleJava8(DataSource dataSource) throws SQLException {
		Connection connection;
		connection = dataSource.getConnection();

		List personsList;
		try {
			personsList = DSL.using(connection)
					.select()
					.from("people")
					.fetch()
					.map(record -> {
						Person person = new Person();
						person.setFirstName(record.get("firstName", String.class));
						person.setLastName(record.get("lastName", String.class));
						person.setAddressStreet(record.get("addressStreet", String.class));
						person.setAddressCity(record.get("addressCity", String.class));
						person.setAddressState(record.get("addressState", String.class));
						person.setAddressZip(record.get("addressZip", String.class));
						return person;
					});
		} finally {
			if (connection != null ) connection.close();
		}

		return personsList;
	}

	public static class Person {

		private String firstName;
		private String lastName;
		private String addressStreet;
		private String addressCity;
		private String addressState;
		private String addressZip;
		public String getFirstName() {
			return firstName;
		}

		public void setFirstName(final String firstName) {
			this.firstName = firstName;
		}

		public String getLastName() {
			return lastName;
		}

		public void setLastName(final String lastName) {
			this.lastName = lastName;
		}

		public String getAddressStreet() {
			return addressStreet;
		}

		public void setAddressStreet(final String addressStreet) {
			this.addressStreet = addressStreet;
		}

		public String getAddressCity() {
			return addressCity;
		}

		public void setAddressCity(final String addressCity) {
			this.addressCity = addressCity;
		}

		public String getAddressState() {
			return addressState;
		}

		public void setAddressState(final String addressState) {
			this.addressState = addressState;
		}

		public String getAddressZip() {
			return addressZip;
		}

		public void setAddressZip(final String addressZip) {
			this.addressZip = addressZip;
		}
	}
}
