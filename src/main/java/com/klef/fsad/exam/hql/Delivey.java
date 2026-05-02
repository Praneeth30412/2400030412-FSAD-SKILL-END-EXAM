package com.klef.fsad.exam.hql;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "delivery_table")
public class Delivey 
{
	

	@Id
	@Column(name="pid")
	private int id;

	@Column(name="pname", length=50, nullable=false)
	private String name;

	@Column(nullable=false)
	private String date;


	@Column(length=30, nullable=false)
	private String status;
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDate() {
		return date;
	}


	public void setDate(String date) {
		this.date = date;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	@Override
	public String toString() {
		return "Delivey [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
	}




}