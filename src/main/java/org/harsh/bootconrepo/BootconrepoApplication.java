package org.harsh.bootconrepo;

import org.harsh.bootconrepo.dto.ContactDTO;
import org.harsh.bootconrepo.services.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = { "org.harsh.bootconrepo.services" })
@EntityScan(basePackages = { "org.harsh.bootconrepo.entity" })
@EnableJpaRepositories(basePackages = { "org.harsh.bootconrepo.repository" })
public class BootconrepoApplication implements CommandLineRunner {

	@Autowired
	ContactService contactService;

	public static void main(String[] args) {
		SpringApplication.run(BootconrepoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		ContactDTO dtoContact = contactService.getContactById(90);

		System.out.println(dtoContact);

	}

}
