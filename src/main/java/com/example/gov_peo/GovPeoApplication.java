package com.example.gov_peo;

import java.util.TimeZone;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//impor

@SpringBootApplication
public class GovPeoApplication {

	public static void main(String[] args) {
                TimeZone.setDefault(TimeZone.getTimeZone("UTC+8"));
		SpringApplication.run(GovPeoApplication.class, args);
	}

}
