package com.tss.bankingapp;

import com.tss.bankingapp.entity.TempRepo;
import com.tss.bankingapp.entity.WebHook;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Service;

@SpringBootApplication
@Service
@RequiredArgsConstructor
public class BankingJpaAppApplication {
//	private final TempRepo tempRepo;
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(BankingJpaAppApplication.class, args);

//		System.out.println(context.getBean(BankingJpaAppApplication.class).tempRepo.existsRecord(2L, WebHook.B, 10L));
	}

}
