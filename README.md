# 病历管理系统 (Medical Record Management System)

## 项目简介

病历管理系统是一个基于 Spring Boot 的医疗信息管理系统，提供患者管理、医生排班、病历管理、处方管理和预约挂号等功能。系统采用分层架构设计，后端使用 Spring Boot + JPA，前端使用 Thymeleaf 模板引擎 + Bootstrap 5，数据库使用 H2 内存数据库。

## 技术栈

- **后端框架**: Spring Boot 3.2.0
- **安全框架**: Spring Security
- **模板引擎**: Thymeleaf + Thymeleaf Extras Spring Security
- **前端框架**: Bootstrap 5.3.2 + Bootstrap Icons
- **数据库**: H2 Database (内存模式)
- **ORM**: Spring Data JPA (Hibernate)
- **构建工具**: Maven
- **Java 版本**: 17

## 功能模块

### 1. 患者管理
- 患者信息录入（姓名、性别、出生日期、身份证号、血型、过敏史等）
- 患者信息查询与搜索
- 患者信息编辑与删除

### 2. 医生管理
- 医生信息展示
- 按科室筛选医生
- 查看医生排班

### 3. 科室管理
- 科室信息展示
- 查看科室下所有医生

### 4. 预约管理
- 创建预约（选择患者、医生、日期、时间）
- 预约状态管理（已预约、已完成、已取消）
- 预约容量检查（超出医生每日最大预约数时拦截）

### 5. 病历管理
- 创建病历（主诉、诊断、现病史、既往史、体格检查、治疗意见、医嘱）
- 病历详情查看（包含关联的处方和检查记录）
- 按患者查询病历

### 6. 处方管理
- 开具处方（药品名称、规格、用量、频次、用法）
- 处方关联病历
- 处方列表查看

### 7. 检查管理
- 添加检查项目（检查名称、类型、部位、结果、结论）
- 检查关联病历
- 检查列表查看

### 8. 用户认证
- 用户登录/登出
- 用户注册
- 基于角色的权限控制（ADMIN / DOCTOR / USER）

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+

### 运行步骤

1. 克隆项目并进入目录

```bash
cd repo
```

2. 编译项目

```bash
mvn clean package -DskipTests
```

3. 运行项目

```bash
java -jar target/medical-record-system-1.0.0.jar
```

或者直接使用 Maven 运行：

```bash
mvn spring-boot:run
```

4. 访问系统

打开浏览器访问: http://localhost:8080

### 默认账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | admin123 |
| 医生 | doctor | doc123 |
| 普通用户 | user | user123 |

### H2 数据库控制台

访问地址: http://localhost:8080/h2-console

- JDBC URL: `jdbc:h2:mem:medicaldb`
- 用户名: `sa`
- 密码: (留空)

## 项目结构

```
src/main/java/com/medical/
├── MedicalApplication.java          # 应用入口
├── config/
│   ├── SecurityConfig.java          # Spring Security 配置
│   └── DataInitializer.java         # 数据初始化（种子数据）
├── model/
│   ├── User.java                    # 用户模型
│   ├── Patient.java                 # 患者模型
│   ├── Doctor.java                  # 医生模型
│   ├── Department.java              # 科室模型
│   ├── Appointment.java             # 预约模型
│   ├── MedicalRecord.java           # 病历模型
│   ├── Prescription.java            # 处方模型
│   └── Examination.java             # 检查模型
├── repository/
│   ├── UserRepository.java
│   ├── PatientRepository.java
│   ├── DoctorRepository.java
│   ├── DepartmentRepository.java
│   ├── AppointmentRepository.java
│   ├── MedicalRecordRepository.java
│   ├── PrescriptionRepository.java
│   └── ExaminationRepository.java
├── service/
│   ├── UserService.java
│   ├── PatientService.java
│   ├── DoctorService.java
│   ├── DepartmentService.java
│   ├── AppointmentService.java
│   ├── MedicalRecordService.java
│   ├── PrescriptionService.java
│   └── ExaminationService.java
├── controller/
│   ├── AuthController.java          # 登录/注册
│   ├── DashboardController.java     # 首页/管理面板
│   ├── PatientController.java
│   ├── DoctorController.java
│   ├── DepartmentController.java
│   ├── AppointmentController.java
│   ├── MedicalRecordController.java
│   ├── PrescriptionController.java
│   └── ExaminationController.java
├── dto/
│   ├── LoginDTO.java
│   ├── RegisterDTO.java
│   ├── PatientDTO.java
│   ├── AppointmentDTO.java
│   ├── MedicalRecordDTO.java
│   └── PrescriptionDTO.java
└── exception/
    ├── GlobalExceptionHandler.java
    └── ResourceNotFoundException.java

src/main/resources/
├── application.properties
├── templates/
│   ├── layout.html                  # 公共布局模板
│   ├── index.html                   # 首页
│   ├── error.html                   # 错误页面
│   ├── auth/
│   │   ├── login.html              # 登录页
│   │   └── register.html           # 注册页
│   ├── patients/
│   │   ├── list.html               # 患者列表
│   │   ├── detail.html             # 患者详情
│   │   └── create.html             # 新增/编辑患者
│   ├── doctors/
│   │   ├── list.html               # 医生列表
│   │   └── schedule.html           # 医生详情/排班
│   ├── departments/
│   │   └── list.html               # 科室列表
│   ├── appointments/
│   │   ├── list.html               # 预约列表
│   │   └── create.html             # 新建预约
│   ├── records/
│   │   ├── list.html               # 病历列表
│   │   ├── create.html             # 创建病历
│   │   └── detail.html             # 病历详情
│   ├── prescriptions/
│   │   ├── list.html               # 处方列表
│   │   └── create.html             # 开具处方
│   ├── examinations/
│   │   ├── list.html               # 检查列表
│   │   └── create.html             # 添加检查
│   └── admin/
│       └── dashboard.html          # 管理面板
└── static/
    ├── css/style.css
    └── js/main.js
```

## 种子数据

系统启动时会自动初始化以下数据：

- **科室**: 内科、外科、儿科、妇产科、眼科
- **医生**: 张伟（心血管内科主任医师）、李娜（消化内科副主任医师）、王强（普通外科主任医师）、赵敏（小儿内科副主任医师）
- **患者**: 刘明、陈芳、孙磊
- **预约**: 两个示例预约记录
- **用户**: admin/admin123、doctor/doc123、user/user123

## 注意事项

1. 本系统使用 H2 内存数据库，数据在应用重启后会丢失。如需持久化，请修改 `application.properties` 中的数据库配置。
2. 默认关闭了 CSRF 保护以简化开发，生产环境请启用。
3. 静态资源路径配置为 `/static/**`，CSS 和 JS 文件通过 CDN 引入 Bootstrap 库。