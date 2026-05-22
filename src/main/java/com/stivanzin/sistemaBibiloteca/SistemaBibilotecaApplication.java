package com.stivanzin.sistemaBibiloteca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

@EnableSpringDataWebSupport(pageSerializationMode = EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO)
@SpringBootApplication
public class SistemaBibilotecaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemaBibilotecaApplication.class, args);
	}

}
