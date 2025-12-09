public class ClockController {

    @GetMapping("/current-time")
    public String getCurrentTime() {
        // Logic to retrieve the current time
        return LocalTime.now().toString();
    }
}