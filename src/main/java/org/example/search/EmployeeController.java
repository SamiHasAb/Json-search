package org.example.search;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

  @Autowired
  private EmployeeService employeeService;

  @PostMapping("/search")
  public ResponseEntity<List<Employee>> searchEmployees(@RequestBody Map<String, String> searchParams) {
    List<Employee> employees = employeeService.searchEmployees(searchParams);
    return ResponseEntity.ok(employees);
  }

  @GetMapping
  public ResponseEntity<List<Employee>> getAllEmployees() {
    List<Employee> employees = employeeService.getAllEmployees();
    return ResponseEntity.ok(employees);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
    Employee employee = employeeService.getEmployeeById(id);
    if (employee != null) {
      return ResponseEntity.ok(employee);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @PostMapping
  public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
    Employee createdEmployee = employeeService.createEmployee(employee);
    return ResponseEntity.ok(createdEmployee);
  }

  @GetMapping("/statistics")
  public ResponseEntity<Map<String, Object>> getStatistics() {
    Map<String, Object> statistics = employeeService.getEmployeeStatistics();
    return ResponseEntity.ok(statistics);
  }

  @GetMapping("/search-examples")
  public ResponseEntity<Map<String, Object>> getSearchExamples() {
    Map<String, Object> examples = new HashMap<>();

    examples.put("message", "Send a POST request to /api/employees/search with a JSON body containing search criteria");
    examples.put("example_queries", Map.of(
        "searchByName", Map.of("name", "John"),
        "searchByDepartment", Map.of("department", "Engineering"),
        "searchByAgeRange", Map.of("age", "30"),
        "searchByPerformance", Map.of("performance", "EXCELLENT"),
        "searchActiveFullTime", Map.of("active", "true", "fulltime", "true"),
        "searchBySkills", Map.of("skills", "Java"),
        "searchMarriedWithKids", Map.of("married", "true", "numberofkids", "2"),
        "searchByEducation", Map.of("educationlevel", "MASTER"),
        "searchByExperience", Map.of("yearsofexperience", "5"),
        "searchBySalaryRange", Map.of("salary", "80000")
    ));

    return ResponseEntity.ok(examples);
  }
}
