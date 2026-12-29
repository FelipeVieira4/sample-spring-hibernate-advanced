package com.course.demoHibernate;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.course.demoHibernate.entity.Course;
import com.course.demoHibernate.entity.InstructionDetails;
import com.course.demoHibernate.entity.Instructor;
import com.course.demoHibernate.repository.CourseRepository;
import com.course.demoHibernate.repository.InstructionDetailsRepository;
import com.course.demoHibernate.repository.InstructorRepository;

@SpringBootApplication
public class DemoHibernateApplication implements CommandLineRunner {

    private final InstructorRepository instructorRepository;
    private final InstructionDetailsRepository instructionDetailsRepository;
    private final CourseRepository courseRepository;

    public DemoHibernateApplication(
            InstructorRepository instructorRepository,
            InstructionDetailsRepository instructionDetailsRepository,
            CourseRepository courseRepository) {

        this.instructorRepository = instructorRepository;
        this.instructionDetailsRepository = instructionDetailsRepository;
        this.courseRepository = courseRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoHibernateApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        // Limpando banco
        courseRepository.deleteAll();
        instructorRepository.deleteAll();
        instructionDetailsRepository.deleteAll();

        if (instructorRepository.findAll().isEmpty()) {

            // Criando Instructor
            Instructor instructor = new Instructor(
                    "Felipe",
                    "felipe@gmail.com",
                    new InstructionDetails("Luv2Code", "TI")
            );

            Instructor instructorCreated = instructorRepository.save(instructor);

            instructorCreated.obterDescricao();

            // Criando Courses associados ao Instructor
            Course course1 = new Course("Java Spring Boot", instructorCreated);
            Course course2 = new Course("Hibernate", instructorCreated);
            Course course3 = new Course("JPA", instructorCreated);

            courseRepository.save(course1);
            courseRepository.save(course2);
            courseRepository.save(course3);

            // Listando Courses
            System.out.println("\n--- COURSES CADASTRADOS ---");

            List<Course> courses = courseRepository.findAll();

            for (Course course : courses) {
                System.out.println(
                        "Course [" + course.getId() + "] " +
                        course.getTittle() +
                        " | Instructor: " + course.getInstructor().getName()
                );
            }

            // Excluindo Courses
            courseRepository.deleteAll();

            System.out.println("\n--- VERIFICANDO COURSES ---");

            if (courseRepository.findAll().isEmpty()) {
                System.out.println("Course table está vazia");
            }

            // Verificando Instructor
            System.out.println("\n--- VERIFICANDO INSTRUCTOR ---");

            instructorRepository.findAll()
                    .forEach(Instructor::obterDescricao);

            // Verificando InstructionDetails
            System.out.println("\n--- VERIFICANDO INSTRUCTION DETAILS ---");

            instructionDetailsRepository.findAll()
                    .forEach(InstructionDetails::obterDescricao);
        }
    }
}