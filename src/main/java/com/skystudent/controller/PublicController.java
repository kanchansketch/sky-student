package com.skystudent.controller;

import java.security.Principal;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.skystudent.dto.ResponseDTO;
import com.skystudent.entity.Users;
import com.skystudent.repository.UserRepository;
import com.skystudent.securityConfig.Constant;

@Controller
@RequestMapping
public class PublicController {

	private static final Logger logger=LoggerFactory.getLogger(PublicController.class);
	

	@Autowired
	private UserRepository userRepository; 
	
	@Value("${spring.profiles.active}")
	public String isProd;
	
	
	@RequestMapping
	public String sendServiceRequest(HttpServletRequest request,ModelMap map) {
		logger.info("Open Request form ip {}",request.getRemoteAddr());
		map.addAttribute("price",Constant.amount);
		map.addAttribute("isProd",isProd);
		return "index";
	}
	
	@RequestMapping("/contacts-us")
	public String contactus() {
		return "contacts_us";
	}
	
	@RequestMapping("cancellation_and_refund")
	public String cancellation_and_refund(HttpServletRequest request,ModelMap map) {
		return "cancellation_and_refund";
	}
	
	@RequestMapping("shipping_and_delivery")
	public String shipping_and_delivery(HttpServletRequest request,ModelMap map) {
		return "shipping_and_delivery";
	}
	
	@GetMapping("/login")
	@ResponseBody
	public ModelAndView login(HttpServletRequest req, ModelAndView andView, Principal principal) {

		if (principal == null) {
			String s = req.getParameter("logout");
			if (s != null) {
				andView.addObject("message", "Logout success");
			}
			String errr = req.getParameter("error");
			if (errr != null) {
				andView.addObject("error", "Login Failed");
			}
			andView.setViewName("login");
			return andView;
		}
		else
		{
			  if (req.isUserInRole("ROLE_ADMIN")) {
				  andView.setViewName("redirect:/admin/");
			    }else if(req.isUserInRole("ROLE_USER")) {
			    	andView.setViewName("redirect:/user/");
			    }else {
			    	andView.setViewName("redirect:/home/");
			    }
			return andView;
		}
	}
	
	@GetMapping("/registration")
	public ModelAndView publicRegistrationForm(ModelAndView andView) {
		andView.setViewName("public_registration_form.html");
		return andView;
	}
	
	@RequestMapping("/savePublicUser")
	@ResponseBody
	public ResponseDTO saveUser(@RequestBody Users users, Principal principal, HttpServletRequest request) {
		logger.info("User saving by {}  from ip {} user {}", principal.getName(), request.getRemoteAddr(), users);
		ResponseDTO resp = new ResponseDTO();
		try {
			Users gotIt = this.userRepository.findByEmail(users.getEmail());
			if (gotIt!=null) {
				resp.setStatus("failure");
				resp.setMessage("Username already exists");
				resp.setData(null);
				return resp;
			}
			Users user = this.userRepository.save(users);
			resp.setStatus("success");
			resp.setMessage("User successfully register!");
			resp.setData(user);
			return resp;
		} catch (Exception e) {
			resp.setStatus("failure");
			resp.setMessage(e.getMessage());
			resp.setData(null);
			return resp;
		}
	}
}
