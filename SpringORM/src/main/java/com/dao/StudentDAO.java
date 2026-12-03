package com.dao;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.entity.Student;
@Component
@Transactional
public class StudentDAO {
	@Autowired
	SessionFactory sessionFactory;
	
	public void saveStudent(Student student) {
		Session session=getSession();
		session.persist(student);
	}
	public Student getStudent(int id) {
		Session session=getSession();
		Student student = session.find(Student.class, id);
		return student;
	}
	public Session getSession() {
		Session session=sessionFactory.getCurrentSession();
		return session;
	}
	public void updateStudent(Student st) {
		Session session=getSession();
		session.merge(st);
		System.out.println("update student");
	}
	public void deleteStudent(Student st) {
		Session session=getSession();
		session.remove(st);
		System.out.println("deleted student");
	}
}
