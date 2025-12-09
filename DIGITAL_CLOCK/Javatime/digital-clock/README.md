# Digital Clock Project

This project is a web application that displays a digital clock. It is built using Java and follows the MVC (Model-View-Controller) architecture. The application provides real-time updates of the current time and is designed to be simple and user-friendly.

## Project Structure

- `src/main/java/com/digitalclock/controllers/ClockController.java`: Handles HTTP requests related to clock functionality.
- `src/main/java/com/digitalclock/models/Clock.java`: Represents the clock model with properties and methods to retrieve the current time.
- `src/main/java/com/digitalclock/services/TimeService.java`: Provides methods for time-related operations.
- `src/main/resources/application.properties`: Contains configuration properties for the application.
- `src/main/resources/static/css/style.css`: CSS styles for the web application.
- `src/main/resources/static/js/clock.js`: JavaScript code for clock functionality.
- `src/main/webapp/WEB-INF/views/index.jsp`: Main JSP view displaying the digital clock.
- `src/test/java/com/digitalclock/ClockTests.java`: Unit tests for the `Clock` and `ClockController` classes.
- `pom.xml`: Maven configuration file for dependencies and build settings.

## Getting Started

To run the application, ensure you have Java and Maven installed. Clone the repository and navigate to the project directory. Use the following command to build and run the application:

```bash
mvn spring-boot:run
```

## License

This project is licensed under the MIT License.