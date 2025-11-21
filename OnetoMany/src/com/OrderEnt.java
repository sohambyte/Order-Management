package com;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "`order`")
public class OrderEnt {
	@Id
private int oid;
private String oname;
public int getOid() {
	return oid;
}
public void setOid(int oid) {
	this.oid = oid;
}
public String getOname() {
	return oname;
}
public void setOname(String oname) {
	this.oname = oname;
}

}
