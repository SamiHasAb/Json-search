package org.example.search;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

  private Map<Long, Employee> employeeMap = new HashMap<>();
  private Long nextId = 1L;

  // Sample data for random generation
  private final String[] FIRST_NAMES = {
      "James", "Mary", "John", "Patricia", "Robert", "Jennifer", "Michael", "Linda",
      "William", "Elizabeth", "David", "Barbara", "Richard", "Susan", "Joseph", "Jessica",
      "Thomas", "Sarah", "Charles", "Karen", "Christopher", "Nancy", "Daniel", "Lisa",
      "Matthew", "Betty", "Anthony", "Margaret", "Mark", "Sandra", "Donald", "Ashley",
      "Steven", "Kimberly", "Paul", "Emily", "Andrew", "Donna", "Joshua", "Michelle",
      "Kenneth", "Dorothy", "Kevin", "Carol", "Brian", "Amanda", "George", "Melissa",
      "Edward", "Deborah", "Ronald", "Stephanie", "Timothy", "Rebecca", "Jason", "Laura",
      "Jeffrey", "Helen", "Ryan", "Sharon", "Jacob", "Cynthia", "Gary", "Kathleen",
      "Nicholas", "Amy", "Eric", "Shirley", "Jonathan", "Angela", "Stephen", "Anna",
      "Larry", "Ruth", "Justin", "Brenda", "Scott", "Pamela", "Brandon", "Nicole",
      "Benjamin", "Katherine", "Samuel", "Samantha", "Gregory", "Christine", "Frank", "Emma"
  };

  private final String[] LAST_NAMES = {
      "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis",
      "Rodriguez", "Martinez", "Hernandez", "Lopez", "Gonzalez", "Wilson", "Anderson",
      "Thomas", "Taylor", "Moore", "Jackson", "Martin", "Lee", "Perez", "Thompson",
      "White", "Harris", "Sanchez", "Clark", "Ramirez", "Lewis", "Robinson", "Walker",
      "Young", "Allen", "King", "Wright", "Scott", "Torres", "Nguyen", "Hill", "Flores",
      "Green", "Adams", "Nelson", "Baker", "Hall", "Rivera", "Campbell", "Mitchell",
      "Carter", "Roberts", "Gomez", "Phillips", "Evans", "Turner", "Diaz", "Parker",
      "Cruz", "Edwards", "Collins", "Reyes", "Stewart", "Morris", "Morales", "Murphy",
      "Cook", "Rogers", "Gutierrez", "Ortiz", "Morgan", "Cooper", "Peterson", "Bailey",
      "Reed", "Kelly", "Howard", "Ramos", "Kim", "Cox", "Ward", "Richardson", "Watson",
      "Brooks", "Chavez", "Wood", "James", "Bennett", "Gray", "Mendoza", "Ruiz", "Hughes"
  };

  private final String[] DEPARTMENTS = {
      "Engineering", "Marketing", "Sales", "HR", "Finance", "Operations",
      "IT", "Customer Support", "Product Management", "Research & Development",
      "Quality Assurance", "Business Development", "Legal", "Administration"
  };

  private final String[] POSITIONS = {
      "Software Engineer", "Senior Developer", "Team Lead", "Manager", "Director",
      "Marketing Specialist", "Sales Representative", "HR Specialist", "Financial Analyst",
      "Operations Manager", "System Administrator", "Support Agent", "Product Manager",
      "QA Engineer", "Business Analyst", "Legal Counsel", "Administrative Assistant",
      "Data Scientist", "DevOps Engineer", "UX Designer", "Project Manager"
  };

  private final String[] PERFORMANCE_LEVELS = {"EXCELLENT", "GOOD", "AVERAGE", "POOR"};
  private final String[] EDUCATION_LEVELS = {"HIGH_SCHOOL", "BACHELOR", "MASTER", "PHD"};
  private final String[] BLOOD_GROUPS = {"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"};
  private final String[] NATIONALITIES = {"American", "Canadian", "British", "Australian", "Indian", "Chinese", "German", "French"};
  private final String[] SKILLS_SET = {
      "Java", "Python", "JavaScript", "SQL", "Spring", "React", "Angular", "Vue",
      "Node.js", "AWS", "Docker", "Kubernetes", "Machine Learning", "Data Analysis",
      "Project Management", "Agile Methodology", "Scrum", "DevOps", "CI/CD",
      "Microservices", "REST API", "GraphQL", "MongoDB", "PostgreSQL", "MySQL"
  };

  public EmployeeService() {
    initializeSampleData();
  }

  private void initializeSampleData() {
    System.out.println("Generating 1000 employees...");

    for (int i = 0; i < 1000; i++) {
      Employee employee = generateRandomEmployee();
      employeeMap.put(employee.getId(), employee);
    }

    System.out.println("Generated " + employeeMap.size() + " employees");
  }

  private Employee generateRandomEmployee() {
    ThreadLocalRandom random = ThreadLocalRandom.current();

    String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
    String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
    String name = firstName + " " + lastName;

    int age = random.nextInt(22, 65);
    String phone = generateRandomPhone();
    LocalDate dateOfJoining = generateRandomDate();
    Double salary = generateRandomSalary();
    Boolean active = random.nextBoolean();
    String email = generateEmail(firstName, lastName);
    String department = DEPARTMENTS[random.nextInt(DEPARTMENTS.length)];
    String position = POSITIONS[random.nextInt(POSITIONS.length)];
    Long managerId = random.nextDouble() < 0.7 ? (long) random.nextInt(1, 100) : null;
    BigDecimal annualBonus = generateRandomBonus();
    String employeeCode = "EMP" + String.format("%04d", nextId);
    String description = "Employee working in " + department + " as " + position;

    // Additional fields
    String performance = PERFORMANCE_LEVELS[random.nextInt(PERFORMANCE_LEVELS.length)];
    Boolean married = random.nextBoolean();
    Integer numberOfKids = married ? random.nextInt(0, 5) : 0;
    Boolean fullTime = random.nextDouble() < 0.8; // 80% are full-time
    String address = generateRandomAddress();
    String emergencyContact = generateRandomName();
    String emergencyContactPhone = generateRandomPhone();
    String educationLevel = EDUCATION_LEVELS[random.nextInt(EDUCATION_LEVELS.length)];
    Integer yearsOfExperience = random.nextInt(0, 25);
    String skills = generateRandomSkills();
    String nationality = NATIONALITIES[random.nextInt(NATIONALITIES.length)];
    String bloodGroup = BLOOD_GROUPS[random.nextInt(BLOOD_GROUPS.length)];

    Employee employee = new Employee(
        nextId++, name, age, phone, dateOfJoining, salary, active, email,
        department, position, managerId, annualBonus, employeeCode, description,
        performance, married, numberOfKids, fullTime, address, emergencyContact,
        emergencyContactPhone, educationLevel, yearsOfExperience, skills,
        nationality, bloodGroup
    );

    return employee;
  }

  private String generateRandomPhone() {
    ThreadLocalRandom random = ThreadLocalRandom.current();
    return String.format("(%03d) %03d-%04d",
        random.nextInt(100, 999),
        random.nextInt(100, 999),
        random.nextInt(1000, 9999));
  }

  private LocalDate generateRandomDate() {
    ThreadLocalRandom random = ThreadLocalRandom.current();
    int year = random.nextInt(2000, 2024);
    int month = random.nextInt(1, 13);
    int day = random.nextInt(1, 29); // Simple day generation
    return LocalDate.of(year, month, day);
  }

  private Double generateRandomSalary() {
    ThreadLocalRandom random = ThreadLocalRandom.current();
    double[] salaryRanges = {40000.0, 60000.0, 80000.0, 100000.0, 120000.0, 150000.0};
    double baseSalary = salaryRanges[random.nextInt(salaryRanges.length)];
    return baseSalary + random.nextDouble(5000.0);
  }

  private String generateEmail(String firstName, String lastName) {
    return firstName.toLowerCase() + "." + lastName.toLowerCase() + "@company.com";
  }

  private BigDecimal generateRandomBonus() {
    ThreadLocalRandom random = ThreadLocalRandom.current();
    double bonus = random.nextDouble(1000.0, 15000.0);
    return BigDecimal.valueOf(Math.round(bonus / 100.0) * 100.0); // Round to nearest 100
  }

  private String generateRandomAddress() {
    ThreadLocalRandom random = ThreadLocalRandom.current();
    String[] streets = {"Main St", "Oak Ave", "Pine Rd", "Elm St", "Maple Dr", "Cedar Ln"};
    String[] cities = {"New York", "Los Angeles", "Chicago", "Houston", "Phoenix", "Philadelphia"};
    return random.nextInt(100, 9999) + " " +
        streets[random.nextInt(streets.length)] + ", " +
        cities[random.nextInt(cities.length)];
  }

  private String generateRandomName() {
    String firstName = FIRST_NAMES[ThreadLocalRandom.current().nextInt(FIRST_NAMES.length)];
    String lastName = LAST_NAMES[ThreadLocalRandom.current().nextInt(LAST_NAMES.length)];
    return firstName + " " + lastName;
  }

  private String generateRandomSkills() {
    ThreadLocalRandom random = ThreadLocalRandom.current();
    int numSkills = random.nextInt(3, 8);
    Set<String> selectedSkills = new HashSet<>();

    while (selectedSkills.size() < numSkills) {
      selectedSkills.add(SKILLS_SET[random.nextInt(SKILLS_SET.length)]);
    }

    return String.join(", ", selectedSkills);
  }

  public List<Employee> searchEmployees(Map<String, String> searchParams) {
    List<Employee> employees = employeeMap.values().stream()
        .filter(employee -> matchesAllCriteria(employee, searchParams))
        .collect(Collectors.toList());

    System.out.println("Search with params " + searchParams + " returned " + employees.size() + " employees");
    return employees;
  }

  private boolean matchesAllCriteria(Employee employee, Map<String, String> searchParams) {
    for (Map.Entry<String, String> entry : searchParams.entrySet()) {
      String fieldName = entry.getKey();
      String searchValue = entry.getValue();

      if (!matchesCriteria(employee, fieldName, searchValue)) {
        return false;
      }
    }
    return true;
  }

  private boolean matchesCriteria(Employee employee, String fieldName, String searchValue) {
    if (searchValue == null || searchValue.trim().isEmpty()) {
      return true;
    }

    try {
      switch (fieldName.toLowerCase()) {
        case "id":
          return employee.getId().toString().equals(searchValue);
        case "name":
          return containsIgnoreCase(employee.getName(), searchValue);
        case "age":
          return employee.getAge().toString().equals(searchValue);
        case "phone":
          return containsIgnoreCase(employee.getPhone(), searchValue);
        case "dateofjoining":
          return employee.getDateOfJoining().toString().equals(searchValue);
        case "salary":
          return employee.getSalary().toString().equals(searchValue);
        case "active":
          return employee.getActive().toString().equalsIgnoreCase(searchValue);
        case "email":
          return containsIgnoreCase(employee.getEmail(), searchValue);
        case "department":
          return containsIgnoreCase(employee.getDepartment(), searchValue);
        case "position":
          return containsIgnoreCase(employee.getPosition(), searchValue);
        case "managerid":
          return employee.getManagerId() != null &&
              employee.getManagerId().toString().equals(searchValue);
        case "annualbonus":
          return employee.getAnnualBonus() != null &&
              employee.getAnnualBonus().toString().equals(searchValue);
        case "employeecode":
          return containsIgnoreCase(employee.getEmployeeCode(), searchValue);
        case "description":
          return containsIgnoreCase(employee.getDescription(), searchValue);
        case "performance":
          return containsIgnoreCase(employee.getPerformance(), searchValue);
        case "married":
          return employee.getMarried().toString().equalsIgnoreCase(searchValue);
        case "numberofkids":
          return employee.getNumberOfKids().toString().equals(searchValue);
        case "fulltime":
          return employee.getFullTime().toString().equalsIgnoreCase(searchValue);
        case "address":
          return containsIgnoreCase(employee.getAddress(), searchValue);
        case "emergencycontact":
          return containsIgnoreCase(employee.getEmergencyContact(), searchValue);
        case "emergencycontactphone":
          return containsIgnoreCase(employee.getEmergencyContactPhone(), searchValue);
        case "educationlevel":
          return containsIgnoreCase(employee.getEducationLevel(), searchValue);
        case "yearsofexperience":
          return employee.getYearsOfExperience().toString().equals(searchValue);
        case "skills":
          return containsIgnoreCase(employee.getSkills(), searchValue);
        case "nationality":
          return containsIgnoreCase(employee.getNationality(), searchValue);
        case "bloodgroup":
          return containsIgnoreCase(employee.getBloodGroup(), searchValue);
        default:
          return true; // Ignore unknown fields
      }
    } catch (Exception e) {
      return false; // If any error occurs during comparison, skip this criteria
    }
  }

  private boolean containsIgnoreCase(String source, String searchTerm) {
    if (source == null || searchTerm == null) {
      return false;
    }
    return source.toLowerCase().contains(searchTerm.toLowerCase());
  }

  public List<Employee> getAllEmployees() {
    return new ArrayList<>(employeeMap.values());
  }

  public Employee getEmployeeById(Long id) {
    return employeeMap.get(id);
  }

  public Employee createEmployee(Employee employee) {
    employee.setId(nextId++);
    employee.setCreatedAt(LocalDateTime.now());
    employee.setUpdatedAt(LocalDateTime.now());
    employeeMap.put(employee.getId(), employee);
    return employee;
  }

  // Additional method to get statistics
  public Map<String, Object> getEmployeeStatistics() {
    Map<String, Object> stats = new HashMap<>();

    stats.put("totalEmployees", employeeMap.size());
    stats.put("activeEmployees", employeeMap.values().stream().filter(Employee::getActive).count());
    stats.put("averageAge", employeeMap.values().stream().mapToInt(Employee::getAge).average().orElse(0.0));
    stats.put("averageSalary", employeeMap.values().stream().mapToDouble(Employee::getSalary).average().orElse(0.0));

    Map<String, Long> deptStats = employeeMap.values().stream()
        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
    stats.put("employeesByDepartment", deptStats);

    Map<String, Long> performanceStats = employeeMap.values().stream()
        .collect(Collectors.groupingBy(Employee::getPerformance, Collectors.counting()));
    stats.put("employeesByPerformance", performanceStats);

    return stats;
  }
}

