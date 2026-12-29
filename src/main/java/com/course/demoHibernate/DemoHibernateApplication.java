package com.course.demoHibernate;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.course.demoHibernate.entity.InstructionDetails;
import com.course.demoHibernate.entity.Instructor;
import com.course.demoHibernate.repository.InstructionDetailsRepository;
import com.course.demoHibernate.repository.InstructorRepository;

@SpringBootApplication
public class DemoHibernateApplication implements CommandLineRunner{
	private final InstructorRepository instructorRepository;
	private final InstructionDetailsRepository instructionDetailsRepository;

	public DemoHibernateApplication(InstructorRepository instructorRepository,
									InstructionDetailsRepository instructionDetailsRepository
	) {
		this.instructorRepository = instructorRepository;
		this.instructionDetailsRepository = instructionDetailsRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(DemoHibernateApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		instructionDetailsRepository.deleteAll();
		instructorRepository.deleteAll();		

		if (instructorRepository.findAll().isEmpty()){
			Instructor instructor = new Instructor("Felipe", "felipe@gmail.com", new InstructionDetails("Luv2Code","TI"));

			instructor.obterDescricao();

			Instructor instructorCreated = instructorRepository.save(instructor);

			instructorCreated.obterDescricao();

			instructorRepository.deleteAll();

			List<Instructor> listaInstrcutor = instructorRepository.findAll();
			if (listaInstrcutor.isEmpty()) {
				System.out.println("Instructor table está vazia");
			} else {
				for (Instructor i : listaInstrcutor){
					i.obterDescricao();
				}
			}
			List<InstructionDetails> listaInstructionDetails = instructionDetailsRepository.findAll();
			if (listaInstructionDetails.isEmpty()) {
				System.out.println("Instructor Details table está vazia");
			} else {
				for (InstructionDetails i : listaInstructionDetails){
					i.obterDescricao();
				}
			}
		}
	}
}
