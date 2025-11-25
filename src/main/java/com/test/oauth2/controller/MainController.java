package com.test.oauth2.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.test.oauth2.dto.CustomOAuth2User;
import com.test.oauth2.entity.User;
import com.test.oauth2.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MainController {

	private final UserRepository repo;
	
	@GetMapping("/")
	public String index() {
		
		return "index";
	}
	
	@GetMapping("/login")
	public String login() {
		
		return "login";
	}
	
	@GetMapping("/member")
	public String member() {
		
		return "member";
	}

	@GetMapping("/join")
	public String join(@AuthenticationPrincipal CustomOAuth2User oauthUser, Model model) {
		
		if (oauthUser != null) {
			model.addAttribute("email", oauthUser.getUserDTO().getEmail());
			model.addAttribute("name", oauthUser.getUserDTO().getName());
		}
		
		return "join";
	}
	
	@PostMapping("/joinok")
	public String joinok(@AuthenticationPrincipal CustomOAuth2User oauthUser, @RequestParam("email") String email, @RequestParam("name") String name) {
		
		User user = User.builder()
						.name(name)
						.email(email)
						.username(oauthUser.getUsername())
						.role("ROLE_MEMBER")
						.provider(oauthUser.getProvider())
						.providerid(oauthUser.getProviderId())
						.build();
		
		repo.save(user);
		
		return "redirect:/";
	}
}









