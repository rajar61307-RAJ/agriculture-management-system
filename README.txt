AGRICULTURE MANAGEMENT SYSTEM - NO DATABASE VERSION

Requirements:
- JDK 17
- Apache Maven
- Apache Tomcat 10.1+

No MySQL or database setup is needed.

Run:
1. Extract this ZIP.
2. Open the folder in Eclipse or IntelliJ as a Maven project.
3. Run `mvn clean package` in the project folder.
4. Copy target/AgricultureManagementSystem.war into Tomcat 10.1+'s webapps folder.
5. Start Tomcat and open:
   http://localhost:8080/AgricultureManagementSystem/

Demo login:
Email: farmer@example.com
Password: farmer123

Data storage:
- Demo users and crop records are held in application memory.
- New registrations and crops are available while the server is running.
- All data is cleared when Tomcat restarts.
- This is for learning/demo use, not production. Use a database and secure password handling for a real deployment.
