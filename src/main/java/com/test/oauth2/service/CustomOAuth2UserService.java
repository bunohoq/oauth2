package com.test.oauth2.service;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.test.oauth2.dto.CustomOAuth2User;
import com.test.oauth2.dto.GoogleResponse;
import com.test.oauth2.dto.UserDTO;

@Service
//@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

	//private final UserRepository repo;
	
	//DB로부터 개인 정보 > CustomUser 객체(인증 객체)
	
	//리소스 서버(구글)로부터 받아오는 개인 정보 > 인증 객체
	@Override
	public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
		
		OAuth2User oAuth2User = super.loadUser(userRequest);
		System.out.println("구글로부터 받아온 개인 정보 >>>>> " + oAuth2User);
		
		//구글로부터 받아온 개인 정보 >>>>> Name: [103086981924944327104], Granted Authorities: [[OAUTH2_USER, SCOPE_https://www.googleapis.com/auth/userinfo.email, SCOPE_https://www.googleapis.com/auth/userinfo.profile, SCOPE_openid]], User Attributes: [{sub=103086981924944327104, name=in p, given_name=in, family_name=p, picture=https://lh3.googleusercontent.com/a/ACg8ocI5g4MKU7VcJv3zo8Ku35eOGvvK-UdQfPd9aQBRIw4ym504raaa=s96-c, email=pinn.public@gmail.com, email_verified=true}]
		
		//구글 개인 정보 > 파싱
		GoogleResponse oauth2Reponse = new GoogleResponse(oAuth2User.getAttributes());
		
		//- google hong
		//- naver hong
		String username = oauth2Reponse.getProvider() + " " + oauth2Reponse.getName();
		
		System.out.println("username >>>>> " + username);
		
		UserDTO userDTO = UserDTO.builder()
							.username(username)
							.name(oauth2Reponse.getName())
							.role("ROLE_MEMBER")
							.email(oauth2Reponse.getEmail())
							.provider(oauth2Reponse.getProvider())
							.providerId(oauth2Reponse.getProviderId())
							.build();
		
		return new CustomOAuth2User(userDTO);
	}
	
}




















