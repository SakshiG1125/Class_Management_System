package com.controller;

import com.serviceImpl.ServiceImpl;

public class AdminController {
	public static void main(String[] args) {
		ServiceImpl s = new ServiceImpl();
		s.addCourse();
		s.displayCourseDetails();
	}

}
