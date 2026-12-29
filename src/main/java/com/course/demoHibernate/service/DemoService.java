package com.course.demoHibernate.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.course.demoHibernate.entity.Course;
import com.course.demoHibernate.entity.InstructionDetails;
import com.course.demoHibernate.entity.Instructor;
import com.course.demoHibernate.entity.Student;
import com.course.demoHibernate.repository.CourseRepository;
import com.course.demoHibernate.repository.InstructionDetailsRepository;
import com.course.demoHibernate.repository.InstructorRepository;
import com.course.demoHibernate.repository.StudentRepository;

@Service
public class DemoService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final InstructorRepository instructorRepository;
    private final InstructionDetailsRepository instructionDetailsRepository;

    public DemoService(CourseRepository courseRepository,
                       StudentRepository studentRepository,
                       InstructorRepository instructorRepository,
                       InstructionDetailsRepository instructionDetailsRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.instructorRepository = instructorRepository;
        this.instructionDetailsRepository = instructionDetailsRepository;
    }

    @Transactional
    public void executar() {
        limparBanco();

        Instructor carlos = instructorRepository.save(new Instructor(
            "Carlos", "carlos@email.com", new InstructionDetails("CarlosDev", "Xadrez")));
        Instructor marina = instructorRepository.save(new Instructor(
            "Marina", "marina@email.com", new InstructionDetails("MarinaCode", "Ciclismo")));

        Course java = courseRepository.save(new Course("Java", carlos));
        Course spring = courseRepository.save(new Course("Spring Boot", carlos));
        Course hibernate = courseRepository.save(new Course("Hibernate", marina));

        Student joao = studentRepository.save(new Student("João"));
        Student ana = studentRepository.save(new Student("Ana"));
        Student pedro = studentRepository.save(new Student("Pedro"));

        joao.addCourse(java);
        joao.addCourse(spring);
        ana.addCourse(java);
        ana.addCourse(hibernate);

        Long carlosId = carlos.getId();
        Long marinaId = marina.getId();
        Long carlosDetailsId = carlos.getInstructionDetails().getId();
        Long javaId = java.getId();
        Long hibernateId = hibernate.getId();
        Long joaoId = joao.getId();
        Long anaId = ana.getId();
        Long pedroId = pedro.getId();

        imprimirRelatorio("APÓS INSERÇÕES");
        imprimirConsultas();

        courseRepository.updateTittle(javaId, "Java Avançado");
        studentRepository.updateName(joaoId, "João Silva");
        instructorRepository.updateEmail(marinaId, "marina.dev@email.com");
        instructionDetailsRepository.updateHobby(carlosDetailsId, "Fotografia");

        Student pedroAtualizado = studentRepository.findById(pedroId).orElseThrow();
        pedroAtualizado.addCourse(courseRepository.findById(hibernateId).orElseThrow());

        imprimirRelatorio("APÓS ATUALIZAÇÕES");

        Student joaoAtualizado = studentRepository.findById(joaoId).orElseThrow();
        joaoAtualizado.removeCourse(courseRepository.findById(javaId).orElseThrow());

        removerEstudante(anaId);
        removerCurso(hibernateId);
        removerInstrutor(carlosId, marinaId);

        imprimirRelatorio("APÓS REMOÇÕES");
        imprimirConsultas();
    }

    private void limparBanco() {
        courseRepository.deleteAll();
        courseRepository.flush();
        studentRepository.deleteAll();
        instructorRepository.deleteAll();
        instructorRepository.flush();
        instructionDetailsRepository.deleteAll();
        instructionDetailsRepository.flush();
    }

    private void removerEstudante(Long id) {
        Student student = studentRepository.findById(id).orElseThrow();

        for (Course course : new ArrayList<>(student.getListCourses())) {
            student.removeCourse(course);
        }

        studentRepository.delete(student);
    }

    private void removerCurso(Long id) {
        Course course = courseRepository.findById(id).orElseThrow();

        for (Student student : new ArrayList<>(course.getStudents())) {
            course.removeStudent(student);
        }

        courseRepository.delete(course);
    }

    private void removerInstrutor(Long id, Long substitutoId) {
        Instructor instructor = instructorRepository.findById(id).orElseThrow();
        Instructor substituto = instructorRepository.findById(substitutoId).orElseThrow();

        courseRepository.transferCourses(instructor, substituto);

        instructorRepository.delete(instructorRepository.findById(id).orElseThrow());
        instructorRepository.flush();
    }

    private void imprimirRelatorio(String titulo) {
        System.out.println("\n========== " + titulo + " ==========");

        System.out.println("\n--- Instrutores ---");
        instructorRepository.findAllWithDetails().forEach(Instructor::obterDescricao);

        System.out.println("\n--- Cursos ---");
        for (Course course : courseRepository.findAllWithDetails()) {
            String instrutor = course.getInstructor() != null
                ? course.getInstructor().getName()
                : "Sem instrutor";
            List<String> alunos = course.getStudents().stream()
                .map(Student::getName)
                .toList();

            System.out.println(course.getTittle() + " | " + instrutor + " | " + alunos);
        }

        System.out.println("\n--- Estudantes ---");
        for (Student student : studentRepository.findAllWithCourses()) {
            List<String> cursos = student.getListCourses().stream()
                .map(Course::getTittle)
                .toList();

            System.out.println(student.getName() + " | " + cursos);
        }
    }

    private void imprimirConsultas() {
        System.out.println("\n--- Total de alunos por curso ---");
        courseRepository.countStudentsPerCourse()
            .forEach(r -> System.out.println(r.getTittle() + ": " + r.getTotal()));

        System.out.println("\n--- Estudantes sem curso ---");
        studentRepository.findWithoutCourses()
            .forEach(s -> System.out.println(s.getName()));

        System.out.println("\n--- Alunos de Spring Boot ---");
        studentRepository.findByCourseTittle("Spring Boot")
            .forEach(s -> System.out.println(s.getName()));

        System.out.println("\n--- Cursos da Marina ---");
        instructorRepository.findByEmail("marina.dev@email.com")
            .or(() -> instructorRepository.findByEmail("marina@email.com"))
            .ifPresent(i -> courseRepository.findByInstructorId(i.getId())
                .forEach(c -> System.out.println(c.getTittle())));

        System.out.println("\n--- Hobby contendo 'ciclis' ---");
        instructionDetailsRepository.searchByHobby("ciclis")
            .forEach(InstructionDetails::obterDescricao);

        System.out.println("\nDetalhes órfãos: " + instructionDetailsRepository.findOrphans().size());
    }
}