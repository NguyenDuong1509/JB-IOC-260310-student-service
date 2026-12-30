package ra.demo.init_data;

import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ra.demo.model.entity.Classes;
import ra.demo.model.entity.Student;
import ra.demo.repository.ClassRepository;
import ra.demo.repository.StudentRepository;

import java.time.LocalDate;
import java.util.List;

@Component
@AllArgsConstructor

public class InitStudents implements CommandLineRunner {
    private StudentRepository studentRepository;
    private ClassRepository classRepository;
    @Override
    public void run(String... args) throws Exception {
        if(studentRepository.findAll().isEmpty()) {
            Classes classes = classRepository.save(
                    new Classes("JB-IOC-260310", "Java Backend 260310", true, null));
            List<Student> students = List.of(
                    new Student(null,"Nguyễn Văn A",true, LocalDate.of(2010,11,3),"Ninh Bình",classes),
                    new Student(null,"Nguyễn Văn B",false, LocalDate.of(2011,1,5),"Ninh Thuận",classes),
                    new Student(null,"Nguyễn Văn A",true, LocalDate.of(2012,7,9),"Hà Giang",classes)
            );
            studentRepository.saveAll(students);
        }
    }
}
