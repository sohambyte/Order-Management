 package com;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import org.hibernate.Session;

public class Test {
public static void main(String[] args) {
	Session ses=HibernateUtil.getSessionFactory().openSession();
Scanner sc=new Scanner(System.in);
Customer c=new Customer();
System.out.println("Enter Customer Id :");
c.setCid(sc.nextInt());
System.out.println("Enter Customer name :");
c.setCname(sc.next());
//Set<OrderEnt> ol=new HashSet<>();
System.out.println();
System.out.println("Enter How many orders you want to add :");
int num=sc.nextInt();
for(int i=1;i<=num;i++) {
	OrderEnt o=new OrderEnt();
	System.out.println("Enter order no:");
	o.setOid(sc.nextInt());
	System.out.println("Enter order name:");
	o.setOname(sc.next());
	c.getOs().add(o);
}

ses.persist(c);
ses.beginTransaction().commit();
}
}
