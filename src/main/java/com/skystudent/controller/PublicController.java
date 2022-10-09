package com.skystudent.controller;

import java.security.Principal;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping
public class PublicController {

	private static final Logger logger=LoggerFactory.getLogger(PublicController.class);
	
	@RequestMapping
	public String sendServiceRequest(HttpServletRequest request) {
		logger.info("Open Request form ip {}",request.getRemoteAddr());
		return "index";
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
			    }else {
			    	andView.setViewName("redirect:/user/");
			    }
			return andView;
		}
	}
}
