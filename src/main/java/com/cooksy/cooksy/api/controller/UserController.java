package com.cooksy.cooksy.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cooksy.cooksy.business.abstracts.EntityService;
import com.cooksy.cooksy.business.concrete.UserManager;
import com.cooksy.cooksy.core.entity.User;
import com.cooksy.cooksy.core.results.DataResult;
import com.cooksy.cooksy.core.results.Result;

@RestController
@RequestMapping("/api/user/")
public class UserController {

	private EntityService<User> userService;
	
	@Autowired
	public UserController(UserManager userService) {
		this.userService=userService;
	}
	@GetMapping("getall")
	public ResponseEntity<Result> getAll() {	
		
		return ResponseEntity.ok(this.userService.getAll());
	}
	@PostMapping("delete")
	public ResponseEntity<Result> delete(@RequestBody long id){
		Result result=userService.delete(id);
		return ResponseEntity.ok(result);
		
	}
}
