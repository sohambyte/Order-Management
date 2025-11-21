package com;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Customer {
	@Id
private int cid;
private String cname;
@OneToMany(cascade = CascadeType.ALL)
private Set<OrderEnt> os=new HashSet<>();
public int getCid() {
	return cid;
}
public void setCid(int cid) {
	this.cid = cid;
}
public String getCname() {
	return cname;
}
public void setCname(String cname) {
	this.cname = cname;
}
public Set<OrderEnt> getOs() {
	return os;
}
public void setOs(Set<OrderEnt> os) {
	this.os = os;
}

}
