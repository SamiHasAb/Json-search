1. Get Statistics  
   bash
   `curl -X GET http://localhost:8080/api/employees/statistics`
2. Search by Department  
   bash
   `curl -X POST http://localhost:8080/api/employees/search \
   -H "Content-Type: application/json" \
   -d '{"department": "Engineering"}'`
3. Search by Skills  
   bash
   `curl -X POST http://localhost:8080/api/employees/search \
   -H "Content-Type: application/json" \
   -d '{"skills": "Java"}'`
4. Search Active Full-time Employees  
   bash
   ` curl -X POST http://localhost:8080/api/employees/search \
   -H "Content-Type: application/json" \
   -d '{"active": "true", "fulltime": "true"}'`
5. Search by Performance and Department  
   bash
   `curl -X POST http://localhost:8080/api/employees/search \
   -H "Content-Type: application/json" \
   -d '{"performance": "EXCELLENT", "department": "Engineering"}'`
6. Search Married Employees with Kids  
   bash
   `curl -X POST http://localhost:8080/api/employees/search \
   -H "Content-Type: application/json" \
   -d '{"married": "true", "numberofkids": "2"}'`
7. Search by Education Level  
   bash
   `curl -X POST http://localhost:8080/api/employees/search \
   -H "Content-Type: application/json" \
   -d '{"educationlevel": "MASTER"}'`