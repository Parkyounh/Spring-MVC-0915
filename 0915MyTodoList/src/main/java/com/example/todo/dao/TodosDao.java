package com.example.todo.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.example.todo.model.Todo;

@Repository
public class TodosDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public List<Todo> selectAll(){
		return jdbcTemplate.query("select * from todos",new RowMapper<Todo>(){

			@Override
			public Todo mapRow(ResultSet rs, int rowNum) throws SQLException {
				Todo todo = new Todo();
				todo.setId(rs.getInt("id"));
				todo.setTitle(rs.getString("title"));
				todo.setCompleted(rs.getBoolean("completed"));
				return todo;
			}
		});
	}
}
