package com.example.springhomeworkdi.repository;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
	
	public void save(String name) {
		System.out.println(name + "を保存しました");
	}

}
