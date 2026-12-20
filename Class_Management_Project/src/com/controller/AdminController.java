package com.controller;

import com.serviceImpl.ServiceImpl;
import com.service.Service;

public class AdminController {
	public static void main(String[] args) {
		Service s = new ServiceImpl();
		s.addCourse();
		s.displayCourseDetails();
		
		s.addFaculty();
		s.displayFacultyDetails();
	}

}
