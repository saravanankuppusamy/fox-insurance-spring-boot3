package com.foxinsurance.jdbc.policy;

import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PolicyDao {
	private final JdbcTemplate jdbc;

	public PolicyDao(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	public List<Policy> findAll() {
		return jdbc.query("select * from policy order by id", (rs, n) -> new Policy(rs.getLong("id"),
				rs.getString("customer_name"), rs.getString("product_type"), rs.getDouble("premium")));
	}

	public int create(String name, String type, double premium) {
		return jdbc.update("insert into policy(customer_name,product_type,premium) values (?,?,?)", name, type,
				premium);
	}
}
