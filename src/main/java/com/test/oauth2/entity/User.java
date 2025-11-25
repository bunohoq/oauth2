package com.test.oauth2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Getter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tblUser")
public class User {
	
	@Id
	@SequenceGenerator(name = "seqUserGen", allocationSize = 1, sequenceName = "seqUser")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqUserGen")
	private Long seq;
	
	private String name;
	private String username;
	private String email;
	private String role;
	private String provider;
	private String providerid;

}
