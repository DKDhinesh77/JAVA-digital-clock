# Digital Clock Application

This project is a simple digital clock web application built using Java. It displays the current time and allows users to interact with the clock functionality.

## Features

- Displays the current time.
- Updates the time dynamically.
- Simple and intuitive user interface.

## Setup Instructions

1. Clone the repository:
   ```
   git clone <repository-url>
   ```

2. Navigate to the project directory:
   ```
   cd digital-clock
   ```

3. Build the project using Maven:
   ```
   mvn clean install
   ```

4. Run the application on a servlet container (e.g., Apache Tomcat).

5. Open your web browser and go to `http://localhost:8080/digital-clock`.

## Project Structure

- `src/main/java/com/digitalclock/controller`: Contains the controller classes.
- `src/main/java/com/digitalclock/model`: Contains the model classes.
- `src/main/java/com/digitalclock/service`: Contains the service classes.
- `src/main/resources`: Contains configuration files.
- `src/main/webapp`: Contains web application files including JSP and web.xml.
- `src/test/java/com/digitalclock`: Contains unit tests for the application.

## License

This project is licensed under the MIT License.