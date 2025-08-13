package com.example.board.domain;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data  // 기본적으로 많이 사용하는 메서드를 모아둔 것
@NoArgsConstructor
@AllArgsConstructor
@Entity // 테이블 생성
@Table(name = "users")
public class User {
	
	@Id // 기본키로 해라
	@GeneratedValue(strategy = GenerationType.IDENTITY) // 자동으로 순번 넣어주는 것 
	private int id; // 회원번호
	
	// not null 설정, 글자수설정, 중복불가능
	@Column(nullable = false, length =50, unique = true) 
	private String username; // 아이디
	
	@Column(length = 100)
	private String password; // 비밀번호
	
	@Column(nullable = false, length = 100)
	private String email; // 이메일	
	
	@Enumerated(EnumType.STRING)
	private RoleType role;
	
	// 현재 날짜로 생성
	@CreationTimestamp
	private Timestamp createDate;
	

}
