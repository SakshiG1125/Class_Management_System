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
	
	Course course = new Course();
	Faculty faculty = new Faculty();
	Batch batch = new Batch();
	Student student = new Student();
	boolean isCourseAdded = false;
	boolean isFacultyAdded = false;
	boolean isBatchAdded = false;
	boolean isStudentAdded = false;

	@Override
	public void addCourse() {
		System.out.println("Enter the course Id: ");
		int cId =sc.nextInt();
		course.setCid(cId);

		System.out.println("Enter the Course Name: ");
		String cName = sc.next();
		course.setCname(cName);
		
		courseList.add(course);

		isCourseAdded = true;
		System.out.println("Course added!");
		

	}

	@Override
	public void displayCourseDetails() {
		if (isCourseAdded = true){
			for(Course c : courseList) {
				System.out.println(c);
			}
		}else {
			System.out.println("Add the course Details First! ");
			addCourse();
		}
		

	}

	@Override
	public void addFaculty() {
		System.out.println("Enter Faculty id: ");
		int Fid = sc.nextInt();
		System.out.println("Enter Faculty Name: ");
		String Fname =sc.next();
		
		System.out.println("Enter the Course Id to assign to Faculty: ");
		int Cid =sc.nextInt();
		
		for(Course c:courseList) {
			if(c.getCid()==Cid) {
				faculty.setCourse(c);
				
			}
			
		}
		

	}

	@Override
	public void displayFacultyDetails() {
		// TODO Auto-generated method stub

	}

	@Override
	public void addBatch() {
		// TODO Auto-generated method stub

	}

	@Override
	public void addStudent() {
		// TODO Auto-generated method stub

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
