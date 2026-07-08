package com.example.springmvcapp.controller;

import java.util.Arrays;
import java.util.List;

import com.example.springmvcapp.DTOs.LoginDTO;
import com.example.springmvcapp.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.springmvcapp.model.User;

@Controller
@RequestMapping("/users")
public class UserController {
	private final UserService userService;

	@Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/login")
	public String login(
			@RequestBody LoginDTO loginDto
	) {
		return userService.login(loginDto.getUsername(), loginDto.getPassword());
	}

	@PostMapping("/register")
	public String register(
			@RequestBody LoginDTO loginDto
	) {
		return userService.register(loginDto.getUsername(), loginDto.getPassword());
	}
}
