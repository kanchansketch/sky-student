package com.skystudent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.skystudent.entity.Payment;
import com.skystudent.repository.PaymentRepo;
import com.skystudent.securityConfig.Constant;

import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication
@EnableSwagger2
@EnableCaching   
@EnableScheduling
public class SkyStudentApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SkyStudentApplication.class, args);
	}
	
	 @Bean
	   public Docket productApi() {
	      return new Docket(DocumentationType.SWAGGER_2).select()
	         .apis(RequestHandlerSelectors.basePackage("com.skystudent")).build();
	   }

 @Autowired
	private PaymentRepo paymentRepo;
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		Constant.amount=this.paymentRepo.findById(1L).get().getPrice()*100;
		//this.paymentRepo.save(new Payment().setPayment(Constant.amount/100));
	}

}
