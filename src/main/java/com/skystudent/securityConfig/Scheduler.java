package com.skystudent.securityConfig;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.skystudent.repository.ServicesRepo;

@Component
public class Scheduler {

	@Autowired
	private ServicesRepo repo;

	// cron="second minutes hours day month year"
	@Scheduled(cron = "0 18 22 * * *")
	public void cronJobSch() {
		try {
			Date now = new Date();
			SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
			String nowDate = format.format(now);
			System.out.println(nowDate);
			repo.deleteByEndDate(nowDate + "%", nowDate);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
