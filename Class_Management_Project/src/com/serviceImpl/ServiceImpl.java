package com.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.model.Batch;
import com.model.Course;
import com.model.Faculty;
import com.model.Student;
import com.service.Service;

public class ServiceImpl implements Service {
	// Why ArrayList instead of Array?
//	Array	                                  ArrayList
//	Fixed size	                              Dynamic size
//	Size must be specified	                  No need to specify size
//	Can store primitive and object types	  Stores objects (wrapper classes for primitives)
//	Less flexible	                          More flexible
//	Uses length                               Uses size()
	Scanner sc = new Scanner(System.in);

	List<Course> courseList = new ArrayList<Course>();
	List<Faculty> facultyList = new ArrayList<Faculty>();
	List<Batch> batchList = new ArrayList<Batch>();
	List<Student> studentList = new ArrayList<Student>();

	boolean isCourseAdded = false;
	boolean isFacultyAdded = false;
	boolean isBatchAdded = false;
	boolean isStudentAdded = false;

	@Override
	public void addCourse() {
		Course course = new Course();

		System.out.println("Enter the course Id: ");
		int cId = sc.nextInt();

		// Check duplicate Course ID
		for (Course co : courseList) {

			if (co.getCid() == cId) {
				System.out.println("Course ID already exists!");
				return;
			}
		}

		System.out.println("Enter the Course Name: ");
		String cName = sc.next();

		course.setCid(cId);
		course.setCname(cName);

		courseList.add(course);

		System.out.println("Course added!");

	}

	@Override
	public void displayCourseDetails() {
		if (courseList.isEmpty()) {
			System.out.println("No course details available");
			return;
		}

		for (Course c : courseList) {
			System.out.println(c);
		}

	}

	@Override
	public void addFaculty() {
		Faculty faculty = new Faculty();

		System.out.println("Enter Faculty id: ");
		int Fid = sc.nextInt();

		for (Faculty f : facultyList) {
			if (f.getFid() == Fid) {
				System.out.println("Faculty Id already exsits.");
				return;
			}
		}

		System.out.println("Enter Faculty Name: ");
		String Fname = sc.next();

		System.out.println("Enter the Course Id to assign to Faculty: ");
		int Cid = sc.nextInt();
		boolean courseFound = false;

		for (Course c : courseList) {
			if (c.getCid() == Cid) {
				faculty.setCourse(c);
				courseFound = true;
				break;
			}

		}
		if (courseFound) {
			faculty.setFid(Fid);
			faculty.setFname(Fname);

			facultyList.add(faculty);
			System.out.println("Faculty details added successfully!");
		} else {
			System.out.println("Enter valid Id.");
		}

	}

	@Override
	public void displayFacultyDetails() {
		if (facultyList.isEmpty()) {
			System.out.println("No Faculty details available");
			return;
		}

		for (Faculty f : facultyList) {

			System.out.println(f.getFid());
			System.out.println(f.getFname());
			System.out.println(f.getCourse().getCname());

		}

	}

	@Override
	public void addBatch() {
		Batch batch = new Batch();

		System.out.println("Enter Batch Id: ");
		int Bid = sc.nextInt();

		for (Batch b : batchList) {
			if (b.getBid() == Bid) {
				System.out.println("Batch Id already exsits");
				return;
			}
		}
		System.out.println("Enter Batch Name: ");
		String Bname = sc.next();

		System.out.println("Enter Faculty id to assign to Batch: ");
		boolean facultyFound = false;
		int Fid = sc.nextInt();
		for (Faculty f : facultyList) {
			if (f.getFid() == Fid) {
				batch.setFaculty(f);
				facultyFound = true;
				break;

			}
		}
		if (facultyFound) {
			batch.setBid(Bid);
			batch.setBname(Bname);
			batchList.add(batch);
			System.out.println("Batch added successfully!");
		} else {
			System.out.println("Invalid FacultyId");
		}

	}

	@Override
	public void addStudent() {
		Student student = new Student();

	}

	@Override
	public void displayStudentDetails() {
		// TODO Auto-generated method stub

	}

	@Override
	public void updateDetails() {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteDetails() {
		// TODO Auto-generated method stub

	}

}
