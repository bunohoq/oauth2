package com.test.oauth2.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
	
	private Long seq;
	private String username;
	private String name;
	private String email;
	private String role;
	private String provider; //google, naver, kakao
	private String providerId; //
	
}







