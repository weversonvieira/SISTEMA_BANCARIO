package br.edu.infnet.weversonapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class WeversonapiApplication {

	public static void main(String[] args) {

		SpringApplication.run(WeversonapiApplication.class, args);
	}

}
