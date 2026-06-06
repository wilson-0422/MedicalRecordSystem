package com.medical.config;

import com.medical.model.*;
import com.medical.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, DepartmentRepository departmentRepository,
                           DoctorRepository doctorRepository, PatientRepository patientRepository,
                           AppointmentRepository appointmentRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        User admin = new User("admin", passwordEncoder.encode("admin123"), "ADMIN", "系统管理员");
        admin.setEmail("admin@hospital.com");
        userRepository.save(admin);

        User doctor = new User("doctor", passwordEncoder.encode("doc123"), "DOCTOR", "张医生");
        doctor.setEmail("doctor@hospital.com");
        userRepository.save(doctor);

        User user = new User("user", passwordEncoder.encode("user123"), "USER", "普通用户");
        user.setEmail("user@test.com");
        userRepository.save(user);

        Department dept1 = new Department("内科", "诊治内科疾病，包括心血管、呼吸、消化、内分泌等");
        dept1.setLocation("门诊楼2层");
        dept1.setPhone("010-12345601");
        departmentRepository.save(dept1);

        Department dept2 = new Department("外科", "诊治外科疾病，包括普外、骨科、神经外科等");
        dept2.setLocation("门诊楼3层");
        dept2.setPhone("010-12345602");
        departmentRepository.save(dept2);

        Department dept3 = new Department("儿科", "诊治儿童各类疾病");
        dept3.setLocation("门诊楼1层");
        dept3.setPhone("010-12345603");
        departmentRepository.save(dept3);

        Department dept4 = new Department("妇产科", "诊治妇科及产科相关疾病");
        dept4.setLocation("住院楼2层");
        dept4.setPhone("010-12345604");
        departmentRepository.save(dept4);

        Department dept5 = new Department("眼科", "诊治眼科各类疾病");
        dept5.setLocation("门诊楼4层");
        dept5.setPhone("010-12345605");
        departmentRepository.save(dept5);

        Doctor doc1 = new Doctor();
        doc1.setName("张伟");
        doc1.setGender("男");
        doc1.setTitle("主任医师");
        doc1.setSpecialty("心血管内科");
        doc1.setDepartment(dept1);
        doc1.setPhone("13800001001");
        doc1.setEmail("zhangwei@hospital.com");
        doc1.setIntroduction("从事心血管内科临床工作30年，擅长冠心病、高血压、心律失常的诊治");
        doctorRepository.save(doc1);

        Doctor doc2 = new Doctor();
        doc2.setName("李娜");
        doc2.setGender("女");
        doc2.setTitle("副主任医师");
        doc2.setSpecialty("消化内科");
        doc2.setDepartment(dept1);
        doc2.setPhone("13800001002");
        doc2.setEmail("lina@hospital.com");
        doc2.setIntroduction("从事消化内科临床工作15年，擅长胃肠疾病及内镜诊疗");
        doctorRepository.save(doc2);

        Doctor doc3 = new Doctor();
        doc3.setName("王强");
        doc3.setGender("男");
        doc3.setTitle("主任医师");
        doc3.setSpecialty("普通外科");
        doc3.setDepartment(dept2);
        doc3.setPhone("13800001003");
        doc3.setEmail("wangqiang@hospital.com");
        doc3.setIntroduction("从事普外科临床工作25年，擅长腹腔镜微创手术");
        doctorRepository.save(doc3);

        Doctor doc4 = new Doctor();
        doc4.setName("赵敏");
        doc4.setGender("女");
        doc4.setTitle("副主任医师");
        doc4.setSpecialty("小儿内科");
        doc4.setDepartment(dept3);
        doc4.setPhone("13800001004");
        doc4.setEmail("zhaomin@hospital.com");
        doc4.setIntroduction("从事儿科临床工作12年，擅长儿童呼吸道疾病及新生儿疾病诊治");
        doctorRepository.save(doc4);

        Patient pat1 = new Patient();
        pat1.setName("刘明");
        pat1.setGender("男");
        pat1.setBirthDate(LocalDate.of(1985, 3, 15));
        pat1.setIdCard("110101198503151234");
        pat1.setPhone("13900001001");
        pat1.setAddress("北京市朝阳区XX路100号");
        pat1.setBloodType("A");
        pat1.setAllergyHistory("青霉素过敏");
        patientRepository.save(pat1);

        Patient pat2 = new Patient();
        pat2.setName("陈芳");
        pat2.setGender("女");
        pat2.setBirthDate(LocalDate.of(1990, 7, 22));
        pat2.setIdCard("110101199007221234");
        pat2.setPhone("13900001002");
        pat2.setAddress("北京市海淀区XX路200号");
        pat2.setBloodType("B");
        patientRepository.save(pat2);

        Patient pat3 = new Patient();
        pat3.setName("孙磊");
        pat3.setGender("男");
        pat3.setBirthDate(LocalDate.of(2018, 11, 8));
        pat3.setIdCard("110101201811081234");
        pat3.setPhone("13900001003");
        pat3.setAddress("北京市西城区XX路300号");
        pat3.setBloodType("O");
        patientRepository.save(pat3);

        Appointment app1 = new Appointment();
        app1.setPatient(pat1);
        app1.setDoctor(doc1);
        app1.setAppointmentDate(LocalDate.now());
        app1.setAppointmentTime(LocalTime.of(9, 0));
        app1.setStatus("已预约");
        app1.setDescription("胸闷不适，需进一步检查");
        appointmentRepository.save(app1);

        Appointment app2 = new Appointment();
        app2.setPatient(pat2);
        app2.setDoctor(doc2);
        app2.setAppointmentDate(LocalDate.now().plusDays(1));
        app2.setAppointmentTime(LocalTime.of(10, 0));
        app2.setStatus("已预约");
        app2.setDescription("胃痛反复发作");
        appointmentRepository.save(app2);
    }
}