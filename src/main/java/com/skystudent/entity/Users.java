package com.skystudent.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.Email;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Users {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	private String name;
	
	@Column(unique = true,nullable = false)
	@Email(message="Email not valid!")
	private String email;
	private String password;
	private String enabled="1";
	private String role="ROLE_PUBLIC";
	public Users(Long id, String name,String email, String password,String role) {
		super();
		Id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role=role;
	}

	
}
