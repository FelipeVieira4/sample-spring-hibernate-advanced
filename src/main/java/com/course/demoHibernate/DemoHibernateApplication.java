
package com.course.demoHibernate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;
import com.course.demoHibernate.service.DemoService;

@SpringBootApplication
public class DemoHibernateApplication implements CommandLineRunner {

    private final DemoService demoService;

    public DemoHibernateApplication(DemoService demoService) {
        this.demoService = demoService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoHibernateApplication.class, args);
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        demoService.executar();
    }
}
