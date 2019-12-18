package pers.ku.luckystar;

import com.spring4all.swagger.EnableSwagger2Doc;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@EnableSwagger2Doc
@SpringBootApplication
public class LuckystarApplication {

	public static void main(String[] args) {
		SpringApplication.run(LuckystarApplication.class, args);
	}
}
