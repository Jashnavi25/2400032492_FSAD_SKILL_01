package com.klef.fsad.exam.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="hotel_table")
public class Hotel 
{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="hid")
	private int id;
	@Column(name="hname",length = 50,nullable=false,unique=true)
	private String name;
	@Column(name="hdate",length = 50,nullable=false)
	private String date;
	@Column(name="hstatus",length = 20,nullable=false)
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
		return "Hotel [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
	}
}